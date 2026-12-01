package com.example.banque;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.tester.AutoConfigureGraphQlTester;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.graphql.test.tester.GraphQlTester;

@SpringBootTest
@AutoConfigureGraphQlTester
class CompteControllerGraphQLTest {

    @Autowired
    private GraphQlTester graphQlTester;

    @Test
    void shouldSaveCompteAddTransactionAndQueryStats() {
        // 1. Save a compte via Mutation
        String saveMutation = """
                mutation {
                    saveCompte(compte: {
                        solde: 2000.0,
                        dateCreation: "2024-11-18",
                        type: EPARGNE
                    }) {
                        id
                        solde
                        type
                    }
                }
                """;

        Long compteId = graphQlTester.document(saveMutation)
                .execute()
                .path("saveCompte.solde").entity(Double.class).isEqualTo(2000.0)
                .path("saveCompte.type").entity(String.class).isEqualTo("EPARGNE")
                .path("saveCompte.id").entity(Long.class).get();

        // 2. Fetch all comptes & totalSolde
        graphQlTester.document("{ allComptes { id solde type } }")
                .execute()
                .path("allComptes").entityList(Object.class).hasSizeGreaterThan(0);

        graphQlTester.document("{ totalSolde { count sum average } }")
                .execute()
                .path("totalSolde.count").entity(Integer.class).isEqualTo(1)
                .path("totalSolde.sum").entity(Double.class).isEqualTo(2000.0);

        // 3. Add a transaction
        String txMutation = String.format("""
                mutation {
                    addTransaction(transaction: {
                        compteId: %d,
                        montant: 500.0,
                        date: "2024/11/18",
                        type: DEPOT
                    }) {
                        id
                        montant
                        type
                    }
                }
                """, compteId);

        graphQlTester.document(txMutation)
                .execute()
                .path("addTransaction.montant").entity(Double.class).isEqualTo(500.0)
                .path("addTransaction.type").entity(String.class).isEqualTo("DEPOT");

        // 4. Query transactionStats
        graphQlTester.document("{ transactionStats { count sumDepots sumRetraits } }")
                .execute()
                .path("transactionStats.count").entity(Integer.class).isEqualTo(1)
                .path("transactionStats.sumDepots").entity(Double.class).isEqualTo(500.0);
    }
}

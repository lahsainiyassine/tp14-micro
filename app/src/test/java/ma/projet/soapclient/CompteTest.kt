package ma.projet.soapclient

import ma.projet.soapclient.beans.Compte
import ma.projet.soapclient.beans.TypeCompte
import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Date

class CompteTest {
    @Test
    fun comptePropertiesArePreserved() {
        val now = Date()
        val compte = Compte(id = 1L, solde = 4000.0, dateCreation = now, type = TypeCompte.COURANT)
        assertEquals(1L, compte.id)
        assertEquals(4000.0, compte.solde, 0.001)
        assertEquals(now, compte.dateCreation)
        assertEquals(TypeCompte.COURANT, compte.type)
    }
}

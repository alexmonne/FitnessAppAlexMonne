package org.insbaixcamp.fitnessapp
import org.insbaixcamp.fitnessapp.tools.CalculadoraIMC
import org.junit.Test

import org.junit.Assert.*

class CalculadorIMCUnitTest {
    @Test
    fun testCalcularIMC_ValorsStandard(){
        var pes = 65.0
        var alçada = 182
        var imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(19.62, imc, 0.01)
    }
    @Test
    fun testCalcularIMC_AlcadaBaixa() {
        var pes = 60.0
        var alçada = 83
        var imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(87.1, imc, 0.01)
    }
    @Test
    fun testCalcularIMC_AlcadaAlta() {
        var pes = 60.0
        var alçada = 198
        var imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(15.3, imc, 0.01)
    }
    @Test
    fun testCalcularIMC_PesVariat() {
        var imcPrimer = CalculadoraIMC.calcularIMC(55.0, 180)
        assertEquals(16.98, imcPrimer, 0.01)

        var imcSegon = CalculadoraIMC.calcularIMC(65.0, 185)
        assertEquals(18.99, imcSegon, 0.01)
    }
    @Test
    fun testCalcularIMC_PesZero() {
        var imc = CalculadoraIMC.calcularIMC(0.0, 185)
        assertEquals(0.0, imc, 0.0)
    }
    @Test
    fun testCalcularIMC_AlçadaZeroOInvalida() {

        var zero = CalculadoraIMC.calcularIMC(60.0, 0)
        assertEquals(0.0, zero, 0.0)
        var negatiu = CalculadoraIMC.calcularIMC(60.0, -160)
        assertEquals(0.0, negatiu, 0.0)
    }
    @Test
    fun testCalcularIMC_PesNegatiu() {
        var imc = CalculadoraIMC.calcularIMC(-60.0, 160)
        assertEquals(0.0, imc, 0.0)
    }

    @Test
    fun calcularIMC_pes80Alcada200_retorna20() {
        // Arrange: prepara les dades
        val pes = 80.0
        val alcada = 200

        // Act: executa la funció
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert: comprova el resultat
        assertEquals(20.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pes72_5Alcada175_retorna23_67() {
        val pes = 72.5
        val alcada = 175

        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        assertEquals(23.67, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pes65Alcada173_retorna21_72() {
        val pes = 65.0
        val alcada = 173

        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        assertEquals(21.72, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pes1Alcada1_retorna10000() {
        val pes = 1.0
        val alcada = 1

        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        assertEquals(10000.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pes0Alcada0_retorna0() {
        val pes = 0.0
        val alcada = 0

        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pesNegatiu0_01Alcada180_retorna0() {
        val pes = -0.01
        val alcada = 180

        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        assertEquals(0.0, resultat, 0.000001)
    }
    fun calcularIMC_pes70Alcada170_retorna2422() {
        //Exemple teoria
        // Arrange
        val pes = 70.0
        val alcada = 170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        // Assert
        assertEquals(24.22, resultat, 0.1)
    }
    @Test
    fun calcularIMC_pesNaNAlcada170_retorna0() {
        val pes = Double.NaN
        val alcada = 170

        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pesInfinitPositiuAlcada170_retorna0() {
        val pes = Double.POSITIVE_INFINITY
        val alcada = 170

        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        assertEquals(0.0, resultat, 0.000001)
    }
}
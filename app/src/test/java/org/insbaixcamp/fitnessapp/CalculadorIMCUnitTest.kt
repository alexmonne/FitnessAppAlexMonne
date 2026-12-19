package org.insbaixcamp.fitnessapp
import org.insbaixcamp.fitnessapp.tools.CalculadoraIMC
import org.junit.Test

import org.junit.Assert.*

class CalculadorIMCUnitTest {
    @Test
    fun testCalcularIMC(){
        var pes = 70.0
        var alçada = 170
        var imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(24.22, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlcadaBaixa() {
        val pes = 60.0
        val alçada = 90
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(74.07, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlcadaAlta() {
        val pes = 60.0
        val alçada = 200
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(15.0, imc, 0.01)
    }

}

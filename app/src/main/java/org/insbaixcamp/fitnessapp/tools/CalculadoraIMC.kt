package org.insbaixcamp.fitnessapp.tools

import kotlin.math.round

class CalculadoraIMC {
    companion object {
        /**
         * Calcula l'index de massa corporal (IMC) a partir del pes i a la alçada
         * @param pes El pes en kilometres
         * @param alçada La alçada en centimetres
         * @return El valor del IMC en format deciaml
         */
        fun calcularIMC(pes: Double, alçada: Int): Double {
            if(alçada <=0 || pes < 0) return 0.0
            val alturaMetros = alçada.toDouble() / 100
            val imc = pes / (alturaMetros * alturaMetros)
            return round(x = imc * 100) / 100


        }
    }
}
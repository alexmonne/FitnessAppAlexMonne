<img width="812" height="363" alt="image" src="https://github.com/user-attachments/assets/b38fffa8-5a11-49cf-91fa-f4a9505f7d40" /># Informe de Proves Unitàries

**Branca de treball:** `practica-tests-unitaris`  
**Classe provada:** `org.insbaixcamp.fitnessapp.tools.CalculadoraIMC`  
**Classe de proves:** `org.insbaixcamp.fitnessapp.CalculadorIMCUnitTest`

## Activitat 1. Analitza les proves existents
### Taula Activitat 1:
<img width="695" height="441" alt="image" src="https://github.com/user-attachments/assets/6653e53b-1fbd-4bff-858f-53d4bc59e2a6" />

* ** Per què hi ha set mètodes però més de set combinacions d’entrada?
* Pendent de resposta
* **  Quina funció té el tercer paràmetre d’assertEquals?
* Pendent de resposta
* ** Per què no cal un emulador?
* Pendent de resposta

### Resultat inicial


<img width="1775" height="868" alt="Captura de pantalla 2026-12-08 173334" src="https://github.com/user-attachments/assets/ee8178f7-1f04-40d9-8e64-cf8b371d4d97" />


## Activitat 2. Amplia les proves

### Taula Activitat 2:
<img width="645" height="251" alt="image" src="https://github.com/user-attachments/assets/8babcfc3-0bd1-4667-9aa3-e0dbd899f5dc" />

### Implementació dels nous mètodes de prova (Patró AAA)
Afegirem un nou mètode a la `CalculadorIMCUnitTest`
<img width="812" height="363" alt="image" src="https://github.com/user-attachments/assets/6afc93e6-4e86-4557-870a-778cd5431f64" />

Ara es mostra els 6 nous mètodes que s'han afegit a la classe, i com podem veure si que passen i en total tenim 13 proves al arxiu `CalculadorIMCUnitTest`
<img width="1791" height="451" alt="Captura de pantalla 2026-12-08 175434" src="https://github.com/user-attachments/assets/7cee4340-2f6b-494c-9cb0-fd897ad4b96c" />


## Activitat 3. Detecta una regressió

### 1. Simulació de l'error a `CalculadoraIMC.kt`
Anirem a la classe CalculadoraIMC
<img width="1380" height="622" alt="image" src="https://github.com/user-attachments/assets/96ca0a26-ce7f-4f09-9fbf-ee70740b4a1d" />

Canviarem de manera temporalment return round(imc * 100) / 100 per return round(imc)
<img width="725" height="575" alt="image" src="https://github.com/user-attachments/assets/6ab1790b-1fe1-4c6b-890e-632b28d83368" />

### 2. Execució de les proves i detecció de la fallada
Executarem les proves que son 13 proves unitàries, ens **fallen 6 proves**, les altres **7 proves si que passen**.
<img width="1747" height="335" alt="Captura de pantalla 2026-12-08 183414" src="https://github.com/user-attachments/assets/cb1fc360-c51f-4fcf-a60c-ef1a3b48f5e3" />

Un cop acabada la regressió, tornarem a la classe `CalculadoraIMC.kt` i restaurarem la línia original a (`return round(imc * 100) / 100`)
<img width="703" height="447" alt="image" src="https://github.com/user-attachments/assets/19882a7c-1ac9-46a4-b843-151dbe7f5c47" />

Tornarem a executar les proves unitàries, i hauran de passar 13 proves  
<img width="1862" height="472" alt="image" src="https://github.com/user-attachments/assets/0954372e-25a7-4828-a932-1b7d3ff0d707" />

### Taula Activitat 3:





## Activitat 4. Nou requisit: valors no finits

### 1. Fase Red 
Afegirem dues proves unitàries independents a l'arxiu `CalculadorIMCUnitTest.kt`
<img width="812" height="627" alt="image" src="https://github.com/user-attachments/assets/a427d6da-054f-4da4-8f72-20d4bb2a216b" />



# Informe de Proves Unitàries

**Branca de treball:** `practica-tests-unitaris`  
**Classe provada:** `org.insbaixcamp.fitnessapp.tools.CalculadoraIMC`  
**Classe de proves:** `org.insbaixcamp.fitnessapp.CalculadorIMCUnitTest`

## Activitat 1. Analitza les proves existents
### Taula Activitat 1:
<img width="695" height="441" alt="image" src="https://github.com/user-attachments/assets/6653e53b-1fbd-4bff-858f-53d4bc59e2a6" />

** Per què hi ha set mètodes però més de set combinacions d’entrada?
  **Doncs perquè alguns mètodes inclouen dues comprovacions amb el assertEquals per agrupar casos semblants, i aixi sumant 9 combinacions en total.**
**  Quina funció té el tercer paràmetre d’assertEquals?
 **Doncs la seva funció és definir el marge de tolerància, admès entre el valor esperat i el real en comparar decimals, el que fara aixo es que evitara que la prova falli**
** Per què no cal un emulador?
 **No cal emulador perque son proves unitàries locals, i no cal dependre de interficie gràfica ni de Android**

### Resultat inicial


<img width="1775" height="868" alt="Captura de pantalla 2026-12-08 173334" src="https://github.com/user-attachments/assets/ee8178f7-1f04-40d9-8e64-cf8b371d4d97" />


## Activitat 2. Amplia les proves

### Taula Activitat 2:
<img width="645" height="251" alt="image" src="https://github.com/user-attachments/assets/8babcfc3-0bd1-4667-9aa3-e0dbd899f5dc" />


### Implementació dels nous mètodes de prova (Patró AAA)
Afegirem un nou mètode a la `CalculadorIMCUnitTest`

<img width="812" height="363" alt="image" src="https://github.com/user-attachments/assets/6afc93e6-4e86-4557-870a-778cd5431f64" />



Aqui tenim els 5 mètodes de prova autònoms que seran implementats a `CalculadorIMCUnitTest.kt` seguint el patró AAA:


<img width="731" height="470" alt="image" src="https://github.com/user-attachments/assets/2a048352-628a-49c2-8a88-f9ad0d093607" />
<img width="727" height="472" alt="image" src="https://github.com/user-attachments/assets/1a3d1492-0653-4c52-a18b-eeb15f8e6afb" />
<img width="720" height="220" alt="image" src="https://github.com/user-attachments/assets/683d9c33-8eb6-490e-8286-d752aa0915af" />



Ara es mostra els 6 nous mètodes que s'han afegit a la classe, i com podem veure si que passen i en total tenim 13 proves al arxiu `CalculadorIMCUnitTest`

<img width="1791" height="451" alt="Captura de pantalla 2026-12-08 175434" src="https://github.com/user-attachments/assets/7cee4340-2f6b-494c-9cb0-fd897ad4b96c" />



## Activitat 3. Detecta una regressió

### Simulació de l'error a `CalculadoraIMC.kt`
Anirem a la classe CalculadoraIMC

<img width="1380" height="622" alt="image" src="https://github.com/user-attachments/assets/96ca0a26-ce7f-4f09-9fbf-ee70740b4a1d" />



Canviarem de manera temporalment return round(imc * 100) / 100 per return round(imc)

<img width="725" height="575" alt="image" src="https://github.com/user-attachments/assets/6ab1790b-1fe1-4c6b-890e-632b28d83368" />


### Execució de les proves i detecció de la fallada
Executarem les proves que son 13 proves unitàries, ens **fallen 6 proves**, les altres **7 proves si que passen**.

<img width="1747" height="335" alt="Captura de pantalla 2026-12-08 183414" src="https://github.com/user-attachments/assets/cb1fc360-c51f-4fcf-a60c-ef1a3b48f5e3" />


Un cop acabada la regressió, tornarem a la classe `CalculadoraIMC.kt` i restaurarem la línia original a (`return round(imc * 100) / 100`)

<img width="703" height="447" alt="image" src="https://github.com/user-attachments/assets/19882a7c-1ac9-46a4-b843-151dbe7f5c47" />


Tornarem a executar les proves unitàries, i hauran de passar 13 proves  

<img width="1862" height="472" alt="image" src="https://github.com/user-attachments/assets/0954372e-25a7-4828-a932-1b7d3ff0d707" />

### Taula Activitat 3:

<img width="616" height="377" alt="image" src="https://github.com/user-attachments/assets/18d49375-b62a-4864-8c60-7aa77ecb84c9" />


Explica per què algunes proves poden continuar passant malgrat el defecte. Adjunta una captura amb proves fallides i una altra després de restaurar el codi.
**Algunes proves continuen i passan perfectament, i despres tenim les 5 proves amb entrades que no son vàlides, i s'aturen a la validació inicial i no arriben a executar el calcut modificat **

Algunes proves continuen passant per dos motius: les 5 proves amb entrades nul·les o negatives s'aturen a la validació inicial i no arriben a executar el càlcul modificat, i les 2 proves amb resultats enters exactes (20.0 i 10000.0) donen el mateix valor tant si s'arrodoneixen a l'enter com a dos decimals.


## Activitat 4. Nou requisit: valors no finits

### Fase Red, execució dels nous tests
Afegirem dues proves unitàries independents a l'arxiu `CalculadorIMCUnitTest.kt`

<img width="812" height="627" alt="image" src="https://github.com/user-attachments/assets/a427d6da-054f-4da4-8f72-20d4bb2a216b" />

### Fase Execució dels nous tests abans de modificar el codi
Ara executarem totes les proves, tambe les dues proves creades ara mateix que son `Double.NaN` i `Double.POSITIVE_INFINITY`. 
Com es pot veure, passen les 13 proves anteriors i fallen les 2 noves. Fallen les dos creades ara mateix

<img width="1817" height="442" alt="image" src="https://github.com/user-attachments/assets/befd004d-7942-4539-8246-38ca74ba751c" />


### Fase Modificació de la validació inicial
Ara, el que farem es modificar la condició 'if' del arxiu de CalculadoraIMC.kt, perquè aixi també rebutgi els pesos no finits

<img width="781" height="580" alt="image" src="https://github.com/user-attachments/assets/7dd627fb-b0d0-48f2-8a3d-50f21d249d6d" />


### Fase Execució final
Tornarem al arxiu `CalculadorIMCUnitTest.kt i executarem les proves unitaries. Com podem veure tenim 15 proves i passen totes perfectament

<img width="1862" height="515" alt="image" src="https://github.com/user-attachments/assets/7672c686-f294-43ed-b772-61333a5d0bf4" />


Explica per què comprovar només pes < 0 no és suficient.
**Pendent de resposta**


# 🧪 Order System – Testarea sistemelor software

## 📌 Descriere
Acest proiect implementează o clasă `OrderService` care calculează costul total al unei comenzi în funcție de:
- tipul clientului (REGULAR, VIP, LOYAL)
- utilizarea unui cupon
- valoarea comenzii

Testarea a fost realizată folosind:
- JUnit 5 (testare unitară)
- JaCoCo (code coverage)
- PIT (mutation testing)

## ⚙️ Configurație
- OS: Windows 11
- Java: 17
- Maven: 3.9.14
- IDE: Visual Studio Code

## 📊 Code Coverage (JaCoCo)

- Instruction Coverage: 100%
- Branch Coverage: 100%

### Interpretare

Toate instrucțiunile și ramurile codului sunt acoperite de teste.  
Acest lucru indică o acoperire completă a logicii aplicației și o calitate ridicată a testelor unitare.

<img width="1088" height="213" alt="image" src="https://github.com/user-attachments/assets/6e3ac7eb-33f0-4acc-9681-410d33dbe5ff" />


## 💣 Mutation Testing (PIT)

Mutation testing a fost realizat folosind PIT.

### Results:

- Number of Classes: 1  
- Line Coverage: 100% (14/14)  
- Mutation Coverage: 100% (15/15)  
- Test Strength: 100%  

### Interpretare:

- Toți mutanții au fost detectați (mutation coverage 100%)
- Testele sunt foarte eficiente (test strength 100%)
- Nu există mutanți supraviețuitori

  <img width="1985" height="409" alt="image" src="https://github.com/user-attachments/assets/c1178b3c-fb49-4133-9972-2e3f1f2c1bcf" />

## 🧪 Strategii de testare

### ✔️ Clase de echivalență

Input-urile au fost împărțite în clase de echivalență:

- Tip client:
  - REGULAR
  - VIP
  - LOYAL

- Cupon:
  - true
  - false

- Valoare comandă:
  - negativă (invalid)
  - 0 (invalid)
  - valoare normală
  - > 500 (free shipping)

---

### ✔️ Boundary Value Analysis

Au fost testate valorile limită:

- -10 → invalid
- 0 → invalid
- 500 → limită transport
- 600 → transport gratuit

---



## 📐 Diagramă UML

Aplicația conține o clasă principală:

- OrderService → calculează totalul comenzii

<img width="536" height="169" alt="image" src="https://github.com/user-attachments/assets/bb5e1ab1-cdc6-40f9-9a21-367b126ab7ff" />


## 🤖 Utilizarea AI în testare

În realizarea proiectului a fost utilizat ChatGPT pentru generarea unor exemple de teste unitare.

### Prompt utilizat:
"Generează teste JUnit pentru metoda calculateTotal"

### Rezultate:
Testele generate automat au acoperit cazurile generale, dar nu au inclus complet cazurile limită și scenariile invalide.
### Comparație:

| Tip test | Manual | AI |
|--------|--------|----|
| Boundary | ✔️ | ❌ |
| Edge cases | ✔️ | parțial |
| Claritate | ✔️ | mediu |

### Concluzie:
Testele generate automat sunt utile ca punct de pornire, dar testele manuale sunt mai complete și mai precise.


### ✔️ Scenarii testate

- client REGULAR
- client VIP (cu și fără cupon)
- client LOYAL (cu și fără cupon)
- comenzi invalide (0 și negative)
- prag transport gratuit

## ✔️ Exemple de teste

```java
@Test
void vipWithCoupon() {
    double result = service.calculateTotal(200, "VIP", true);
    assertEquals(200 * 0.75 + 20, result, 0.001);
}

@Test
void freeShipping() {
    double result = service.calculateTotal(600, "REGULAR", false);
    assertEquals(600, result, 0.001);
}

@Test
void negativeAmount() {
    assertThrows(IllegalArgumentException.class, () -> {
        service.calculateTotal(-10, "VIP", false);
    });
}
```

## ✅ Concluzie

Proiectul a fost testat folosind tehnici moderne de testare software:

- Code Coverage (JaCoCo) a indicat o acoperire completă (100%)
- Mutation Testing (PIT) a confirmat calitatea testelor (100% mutation score)

Testele implementate acoperă toate cazurile relevante, inclusiv:
- cazuri valide
- cazuri limită (boundary values)
- cazuri invalide

Rezultatele arată că aplicația este bine testată și robustă.


## 📚 Referințe

[1] JaCoCo Documentation, https://www.jacoco.org, Data accesării: 23 aprilie 2026  
[2] PIT Mutation Testing, https://pitest.org, Data accesării: 23 aprilie 2026  
[3] OpenAI, ChatGPT, https://chatgpt.com, Data generării: aprilie 2026  




  

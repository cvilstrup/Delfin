**Gruppe 5D**

(Christoffer, Anton , Mathias Q & Noah H)

\


|                  |                                                         |
| ---------------- | ------------------------------------------------------- |
| **Medlems navn** | **GitHub brugernavne og URL’s**                         |
| Christoffer      | cvilstrup, <https://github.com/cvilstrup>               |
| Anton            | Antontl1, <https://github.com/Antontl1>                 |
| Mathias Q        | mathiasmq, <https://github.com/mathiasmq>               |
| Noah             | MarshmallowClaws, <https://github.com/MarshmallowClaws> |

/

**URL til Delfin Scrumboard**

<https://github.com/users/cvilstrup/projects/2>

/

**URL til Delfin Repo**

<https://github.com/cvilstrup/Delfin>

/

**Hvordan startes programmet**

Programmet startes ved at trykke på den grønne afspilningsknap i toppen af IntelliJ IDEA

Brugeren bliver med det samme præsenteret for hovedmenuen, der der gennem vil føre til submenuer for f.eks. formand, træner, kasserer, indv. medlem etc.

Mulige handlinger vil blive præsenteret med en liste af mulige taster man kan trykke på (som regel 1-5)

0 fungerer i de fleste tilfælde som en tilbage knap der på hovedmenuen vil lukke programmet ned

Når man er inde i programmet er det meget tydeligt forklaret hvad man kan.

**Hvilke krav er lavet**

- Programmet kan oprette et medlem. Når programmet afsluttes (naturligt) vil medlemmet blive tilføjet til en csv fil der hedder `members.csv` 

- Hvis medlemmet opretter sig som konkurrencesvømmer kan medlemmet vælge hvilke svømmediscipliner de vil tilknyttes (rygcrawl, bryst etc.). De kan selv vælge om de vil være tilknyttet til 1 eller flere.

- Træneren kan oprette en svømmetid/træningsresultat til et bestemt medlem der indeholder disciplin (rygcrawl, bryst etc), tiden i sekunder og dato registreringen blev udført. resultaterne gemmes i en csv fil der hedder `swimResults.csv ` 

- Når et medlem oprettes, kan man med et simpelt ja/nej gøre sit nye medlem til en konkurrencesvømmer. Medlemmet kan laves om til et almindeligt medlem hvis man har skiftet mening, gjort det ved en fejl eller har indstillet sin konkurrence karriere. Medlemmet kan også gøres til konkurrencesvømmer igen, hvis det ønskes af medlemmet. 

- Et medlem kan ændres til passivt (eller aktivt hvis medlemmet allerede er passivt) hvor kontingentet også ændres

- Programmet kan opstille en top 5 liste over de bedste tider målt i svømmeklubben (5 tider pr. disciplin pr. hold) hvor tiderne er den rigtige rækkefølge (øverst hurtigst osv.)

- Et medlem kan se alle de svømmetider de tidligere har registeret

- Træneren kan se alle de registerede svømmetider der eksisterer for alle medlemmer

- Programmet fortæller den individuelle bruger hvor meget de skal betale i kontingent og man kan betale beløbet med det samme hvis man ønsker. Ellers vises der en fristdato der tilpasser jeg til datoerne.

- Kontigenten beregnes udfra den fødselsdag som brugeren har skrevet ind da de blev oprettet 

- Siderne forbeholdt til formand, træner og det individuelle medlem er låst og kan kun tilgås med den rigtige email og adgangskode

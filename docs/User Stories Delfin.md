# User stories

## Formand

### US-01 – Registrering af medlemmer

Som formand vil jeg kunne registrere nye medlemmer i systemet, så klubben kan holde styr på sine medlemmer.

**Acceptkriterier:**
- Formanden kan registrere et nyt medlem med navn, fødselsdato, e-mail og password.
- Alderen beregnes ud fra fødselsdatoen.
- En ugyldig fødselsdato giver en fejlbesked, og formanden bliver spurgt igen.
- Medlemmet får automatisk et unikt medlemsnummer.
- To medlemmer kan ikke have samme e-mail.
- Medlemmet gemmes i systemet og findes stadig, når programmet startes igen.
- Formanden får vist en bekræftelse med medlemmets oplysninger.

### US-02 – Registrering af medlemskab

Som formand vil jeg kunne registrere medlemmets ønskede medlemskab, så det fremgår, hvordan medlemmet er tilknyttet klubben.

**Acceptkriterier:**
- Medlemmet kan registreres som aktivt eller passivt.
- Medlemmet kan registreres som motionist eller konkurrencesvømmer.
- En konkurrencesvømmer vælger en eller flere discipliner ved registreringen.
- Junior eller senior bestemmes automatisk ud fra medlemmets alder.
- Formanden kan senere ændre et medlem mellem aktivt og passivt.
- Formanden kan senere ændre et medlem mellem motionist og konkurrencesvømmer, uden at medlemsnummer, status og tider går tabt.
- Medlemskabstypen gemmes på det rigtige medlem.

### US-03 – Oversigt over medlemmer

Som formand vil jeg kunne se en oversigt over klubbens medlemmer, så jeg nemt kan finde deres oplysninger.

**Acceptkriterier:**
- Systemet viser alle registrerede medlemmer.
- Oversigten viser navn, medlemsnummer, fødselsdato, medlemsstatus og medlemstype.
- Konkurrencesvømmere vises med hold og discipliner.
- Hvis klubben ingen medlemmer har, vises en besked om det.

### US-16 – Fjerne medlemmer

Som formand vil jeg kunne fjerne et medlem, der har meldt sig ud, så oversigten kun viser nuværende medlemmer.

**Acceptkriterier:**
- Formanden finder medlemmet med medlemsnummeret.
- Formanden skal bekræfte, før medlemmet fjernes.
- Et medlemsnummer, der ikke findes, giver en fejlbesked.

## Medlem

### US-04 – Se eget medlemskab

Som medlem vil jeg gerne være en del af svømmeklubben Delfinens nye IT-system, sådan at alt info omkring mit svømmeabonnement er samlet ét sted, som jeg kan tjekke når som helst.

**Acceptkriterier:**
- Medlemmet logger ind med sin e-mail og sit password.
- Et forkert login giver en fejlbesked, og medlemmet kan prøve igen eller gå tilbage.
- Medlemmet kan se, hvor meget det betaler i kontingent.
- Medlemmet kan se sin medlemsstatus (aktiv eller passiv).
- Medlemmet kan se, hvornår abonnementet fornyes.
- Medlemmet kan se sin betalingsfrist.

### US-17 – Betale kontingent

Som medlem vil jeg kunne betale mit kontingent, så jeg ikke kommer i restance.

**Acceptkriterier:**
- Medlemmet kan se beløbet og betalingsfristen, før det betaler.
- Medlemmet skal bekræfte betalingen.
- Når medlemmet har betalt, flyttes betalingsfristen ét år frem.
- Medlemmet får en advarsel, hvis betalingsfristen er overskredet.

### US-18 – Se egne træningsresultater

Som konkurrencesvømmer vil jeg kunne se mine egne træningstider, så jeg kan følge med i, om jeg bliver hurtigere.

**Acceptkriterier:**
- Konkurrencesvømmeren kan se sine tider fra medlemsmenuen.
- Tiderne vises med disciplin, tid og dato.
- Tiderne er sorteret med den hurtigste først.
- Hvis svømmeren ingen tider har, vises en besked om det.

## Kasserer

### US-05 – Beregn kontingent

Som kasserer vil jeg have, at systemet beregner kontingentet, så det altid er korrekt.

**Acceptkriterier:**
- Aktiv under 18 år: 1000 kr.
- Aktiv fra 18 år: 1600 kr.
- Aktiv fra 60 år: 1200 kr. (25 % rabat af seniortaksten).
- Passiv: 500 kr., uanset alder.
- Kontingentet følger medlemmets alder i dag, så det skifter automatisk, når medlemmet fylder 18 eller 60.
- Kontingentet ændres med det samme, når et medlem skifter mellem aktivt og passivt.
- Beregningen er testet med JUnit 5, også grænserne ved 18 og 60 år.

### US-06 – Forventet indtægt

Som kasserer vil jeg se det samlede forventede kontingent, så jeg ved, hvad klubben får ind.

**Acceptkriterier:**
- Kassereren skal logge ind for at se oversigten.
- Systemet viser summen af alle medlemmers kontingent for et år.
- Passive medlemmer tæller med 500 kr.
- Summen passer med de nuværende takster og medlemmernes alder i dag.

### US-07 – Restance

Som kasserer vil jeg se, hvilke medlemmer der er i restance, så jeg kan rykke dem.

**Acceptkriterier:**
- Et medlem er i restance, når betalingsfristen er overskredet.
- Listen viser kun medlemmer i restance.
- Listen viser navn, medlemsnummer, e-mail, beløb og betalingsfrist.
- Hvis ingen er i restance, vises en besked om det.
- Et medlem forsvinder fra listen, når det har betalt.
- Listen er testet med JUnit 5.

## Træner

### US-08 – Registrering af træningsresultater

Som træner vil jeg kunne registrere konkurrencesvømmernes bedste træningstider, så jeg kan følge deres præstationer.

**Acceptkriterier:**
- Træneren skal logge ind for at registrere tider.
- Træneren kan vælge en konkurrencesvømmer og en af svømmerens discipliner.
- Tiden registreres i sekunder sammen med datoen.
- En tid på 0 eller derunder bliver afvist.
- Bogstaver eller et disciplinnummer, der ikke findes, giver en fejlbesked og ikke et nedbrud.
- Hvis medlemmet ikke er konkurrencesvømmer, får træneren en besked om det.
- Den bedste tid pr. disciplin bruges i top 5.

### US-09 – Registrering af stævneresultater

Som træner vil jeg kunne registrere svømmernes resultater fra konkurrencer, så jeg kan holde styr på deres præstationer.

**Acceptkriterier:**
- Træneren kan vælge en konkurrencesvømmer.
- Træneren kan registrere stævnets navn, disciplin, placering og tid.
- Placeringen skal være et positivt heltal.
- En svømmer kan have flere stævneresultater.
- Resultaterne gemmes på den rigtige svømmer og findes stadig, når programmet startes igen.
- Træneren kan se en oversigt over stævneresultaterne.

### US-10 – Top 5 svømmere

Som træner vil jeg kunne se de fem bedste svømmere inden for hver svømmedisciplin, så jeg kan udvælge svømmere til konkurrencer.

**Acceptkriterier:**
- Systemet viser top 5 for butterfly, crawl, rygcrawl og brystsvømning.
- Resultaterne opdeles i juniorer og seniorer.
- Svømmerne sorteres efter deres bedste træningstid, med hurtigste tid først.
- Hver svømmer vises kun én gang pr. disciplin, med sin bedste tid.
- Der vises højst fem svømmere pr. disciplin og aldersgruppe.
- Hvis der ingen tider er i en disciplin, vises en besked om det.

## Konkurrencesvømmer

### US-11 – Træner

Som konkurrencesvømmer vil jeg have en træner tilknyttet, så jeg ved, hvem der træner mig.

**Acceptkriterier:**
- Hver konkurrencesvømmer er på et hold, og hvert hold har én træner.
- Træneren følger med, når svømmeren skifter hold.

### US-12 – Hold

Som konkurrencesvømmer vil jeg være på det rigtige hold, så jeg træner med svømmere på min alder.

**Acceptkriterier:**
- Under 18 år kommer man på ungdomsholdet.
- Fra 18 år kommer man på seniorholdet.
- Holdet skifter automatisk, når svømmeren fylder 18.
- Holdet vises i oversigten over medlemmer.

### US-13 – Discipliner

Som konkurrencesvømmer vil jeg være registreret med mine discipliner, så jeg kan blive udtaget i dem.

**Acceptkriterier:**
- En svømmer kan have en eller flere af disciplinerne butterfly, crawl, rygcrawl og brystsvømning.
- Den samme disciplin kan ikke tilføjes to gange.
- Disciplinerne gemmes og findes stadig, når programmet startes igen.

### US-14 – Træningsresultater

Som konkurrencesvømmer vil jeg have min bedste træningstid registreret pr. disciplin, så træneren kan se mit niveau.

**Acceptkriterier:**
- Tid og dato gemmes for hver disciplin.
- Tiderne gemmes og findes stadig, når programmet startes igen.

### US-15 – Stævneresultater

Som konkurrencesvømmer vil jeg have mine stævneresultater registreret, så de tæller med, når der udtages.

**Acceptkriterier:**
- Stævne, disciplin, placering og tid gemmes.
- Svømmeren kan have resultater fra flere stævner.

## Fælles

### US-19 – Login

Som formand, kasserer og træner vil jeg logge ind med e-mail og password, så kun jeg kan bruge mine funktioner.

**Acceptkriterier:**
- Hver rolle skal logge ind, før deres menu vises.
- Et forkert login giver en fejlbesked.
- E-mail og password står i en `.env`-fil og ikke i koden.
- `.env` kommer ikke med på GitHub.

### US-20 – Robust program

Som bruger vil jeg kunne taste forkert uden at programmet går ned, så jeg ikke mister det, jeg er i gang med.

**Acceptkriterier:**
- Bogstaver, hvor der skal stå et tal, giver en fejlbesked og et nyt forsøg.
- En ugyldig dato giver en fejlbesked og et nyt forsøg.
- Et medlemsnummer eller en e-mail, der ikke findes, giver en fejlbesked.
- Hvis datafilen mangler, starter programmet med en tom klub.
- Ugyldige linjer i datafilen springes over, og resten indlæses.

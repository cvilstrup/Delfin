# User stories (samt andre noter)

## **Formand (Mathias)**

US-01 – Registrering af medlemmer (Prioritet: HØJ)

Som formand vil jeg kunne registrere nye medlemmer i systemet, så klubben kan holde styr på sine medlemmer.

Acceptkriterier:

- Formanden kan registrere et nyt medlem med stamoplysninger, herunder navn og alder eller fødselsdato.

- Medlemmet får et unikt medlemsnummer.

- Medlemmet gemmes i systemet.

US-02 – Registrering af medlemskab (Prioritet: HØJ)

Som formand vil jeg kunne registrere medlemmets ønskede medlemskab, så det fremgår, hvordan medlemmet er tilknyttet klubben.

Acceptkriterier:

- Medlemmet kan registreres som aktivt eller passivt.

- Medlemmer kan registreres som fritids svømmere eller konkurrencesvømmere.

- Junior eller senior bestemmes ud fra medlemmets alder(fødselsdato).

- Medlemskabstypen gemmes på det rigtige medlem.

US-03 – Oversigt over medlemmer (Prioritet: MELLEM)

Som formand vil jeg kunne se en oversigt over klubbens medlemmer, så jeg nemt kan finde deres oplysninger.

Acceptkriterier:

- Systemet viser alle registrerede medlemmer.

- Oversigten viser navn, medlemsnummer og medlemskabstype.

**Medlemmer: (Christoffer)**

US-04  - Formand (Prioritet: MELLEM-HØJ) 

Som medlem vil jeg gerne være en del af svømmeklubben Delfinens nye IT-system sådan at alt info omkring mit svømme abonnement er samlet ét sted som jeg kan tjekke når som helst

acceptkriterier:

- Medlem skal kunne se kunne tilgå en side hvor medlemmet kan se hvor meget de betaler i kontingent

- Medlem skal kunen se hvornår abonnementsbetalingen fonyes

\
\


**Kasserer: (Anton)**

US-05 – Beregn kontingent

Som kasserer vil jeg have, at systemet beregner kontingentet, så det altid er korrekt.

  • Aktiv under 18 år: 1000 kr.

  • Aktiv fra 18 år: 1600 kr.

  • Aktiv over 60 år: 1200 kr.

  • Passiv: 500 kr.

US-06 – Forventet indtægt

Som kasserer vil jeg se det samlede forventede kontingent, så jeg ved, hvad klubben får ind.

  • Systemet viser summen af alle medlemmers kontingent.

US07 – Restance

Som kasserer vil jeg se, hvilke medlemmer der er i restance, så jeg kan rykke dem.

  • Listen viser kun medlemmer, der ikke har betalt.

\


**Træner: (Mathias)**

US-08 – Registrering af træningsresultater (Prioritet: MELLEM)

Som træner vil jeg kunne registrere konkurrence svømmernes bedste træningstider, så jeg kan følge deres præstationer.

Acceptkriterier:

- Træneren kan vælge en konkurrencesvømmer og disciplin.

- Systemet gemmer den bedste tid og dato for hver disciplin.

- Et bedre resultat kan erstatte det tidligere bedste resultat.

- Systemet gemmer kun svømmerens bedste træningstid for hver disciplin.

\
\
\


US-09 – Registrering af stævneresultater (Prioritet: HØJ)

Som træner vil jeg kunne registrere svømmernes resultater fra konkurrencer, så jeg kan holde styr på deres præstationer.

Acceptkriterier:

- Træneren kan vælge en konkurrencesvømmer.

- Træneren kan registrere stævne, disciplin, placering og tid.

- En svømmer kan have flere stævneresultater.

- Resultaterne gemmes på den rigtige svømmer.

US-10 – Top 5 svømmere (Prioritet: HØJ)

Som træner vil jeg kunne se de fem bedste svømmere inden for hver svømmedisciplin, så jeg kan udvælge svømmere til konkurrencer.

Acceptkriterier:

- Systemet viser top 5 for butterfly, crawl, rygcrawl og brystsvømning.

- Resultaterne opdeles i juniorer og seniorer.

- Svømmerne sorteres efter deres bedste træningstid, med hurtigste tid først.

- Der vises højst fem svømmere pr. disciplin og aldersgruppe.

\
\
\


**Konkurrencesvømmer: (Anton)**

US-11 - Træner

Som konkurrencesvømmer vil jeg have en træner tilknyttet, så jeg ved, hvem der træner mig.

  • Hver konkurrencesvømmer er registreret med én træner.

US-12 - Hold

Som konkurrencesvømmer vil jeg være på det rigtige hold, så jeg træner med svømmere på min alder.

  • Under 18 år kommer man på ungdomsholdet.

  • Fra 18 år kommer man på seniorholdet.

US-13 – Discipliner

Som konkurrencesvømmer vil jeg være registreret med mine discipliner, så jeg kan blive udtaget i dem.

  • En svømmer kan have en eller flere af disciplinerne butterfly, crawl, rygcrawl og brystsvømning.

US-14 – Træningsresultater

Som konkurrencesvømmer vil jeg have min bedste træningstid registreret pr. disciplin, så træneren kan se mit niveau.

  • Tid og dato gemmes for hver disciplin.

US-15 – Stævneresultater

Som konkurrencesvømmer vil jeg have mine stævneresultater registreret, så de tæller med, når der udtages.

  • Stævne, placering og tid gemmes.

\
\
\


Casen giver ikke et klart svar på det her: 

(Afklare med PO?)

- Det er for eksempel uklart, om medlemskontingent kan betales i rater. Altså skal medlemmer kunne betale deres årlige kontingent i flere rater, eller skal hele beløbet betales på én gang?

* Hvornår skal et medlem betragtes som værende i restance? Er det efter en bestemt betalingsfrist, eller så snart kontingentet ikke er betalt?

Vi ved ikke fra casen om:

- Kontingentet skal betales den 1. januar hvert år eller om det også kan betales månedligt

- Betalingsfristen afhænger af medlemmets indmeldelsesdato. 

- Medlemmer først betragtes som værende i restance efter eksempelvis 14 dage.

* Om de 5 bedste skal findes på baggrund af træningsresultater eller konkurrenceresultater.

\


Spørgsmål vi gerne vil have svar på:

-

**Code review:**

- Lav csv fil med medlemmer (CsvMapper og FileHandler)

- Lav membership klasse (generelt måske kigge på klasser og se om nogle af dem indeholder for meget, og kan splittes op i andre klasser, undersøger single responsibility og andre forhold mellem klasser.) 

- Det er vigtigt at teste restance (når vi når til det)

**Ulrik**

- Sammenlign tider med sig selv som medlem(konkurrencesvømmer) 

- Ændrer kontingentet når man bliver over 18? (skriv evt. test til det)

- Test af systemet af andre personer

# Fee calculator

You have just joined the team that owns the fees in our banking app. Every time a customer makes a transaction, we calculate the fee for it.

The code has three parts:

- `com.example.fees`: the fee calculation. It is older code.
- `com.example.money` and `com.example.statement`: newer code for amounts and monthly fee statements.
- `com.example.transfers`: newer code that charges domestic transfers. Domestic transfers are charged here today; the domestic transfer code in `com.example.fees` is no longer used and will be removed. The transfer repository is a database in production; the tests use an in-memory version.

## Getting started

Clone this repository. Please don't fork it or publish your changes.

You need JDK 21 or newer. Run `./mvnw test` in the terminal (`mvnw.cmd test` on Windows), or run the tests from your IDE.

## Fee rules

These are the rules as the product team describes them. Every customer has one of three plans.

| Transaction | Basic | Premium | Business |
|---|---|---|---|
| Domestic transfer | First 10 per month free, then 2 SEK each | Same as Basic | Free |
| International transfer | 0.5% of the amount in SEK, at least 25 SEK and at most 250 SEK | Half of the Basic fee | Same as Basic |
| Card payment in SEK | Free | Free | Free |
| Card payment in another currency | 1.5% of the amount in SEK, 2% on Saturdays and Sundays | Free | 1.5% of the amount in SEK |
| ATM withdrawal | First 2 per month free, then 5 SEK each | Free | Free |

- Fees are charged in SEK and rounded to whole öre (0.01 SEK).
- The fee is calculated when the customer makes the transaction.
- The exchange rates in the code are simplified for this exercise.

## Monthly statement

Every month, the customer gets a statement of the fees charged that month. It lists each fee in date order and shows the total.

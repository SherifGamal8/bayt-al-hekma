# Tests

Members used: Student Sara (101, grade 9), Teacher Omar (102, Science).
Items used: Book 201, Magazine 202, DVD 203, plus Books 204 to 210.

| # | What I tried | Expected | What happened |
|---|---|---|---|
| 1 | Sara borrows Book 201, then returns it 6 days late | Book shows borrower 101 and Sara 1/3, after return book is available, Sara 0/3, fee EGP 3.00 | Same as expected, fee was EGP 3.00 |
| 2 | Sara borrows Book 201 again and returns it 0 days late | Fee EGP 0.00, both records updated | Fee was EGP 0.00, book available and Sara back to 0/3 |
| 3 | Omar tries to borrow Book 201 while Sara has it | Rejected, nothing changes | "Cannot borrow: item 201 is already borrowed by member 101." Records stayed the same |
| 4 | Omar tries to return Book 201 (Sara has it) | Rejected, nothing changes | "Cannot return: item 201 is held by a different member." Records stayed the same |
| 5 | Sara borrows 201, 202, 203 and then tries 204 | Fourth one is rejected | "Cannot borrow: member 101 reached the limit of 3 items." Sara stayed at 3/3 |
| 6 | Omar borrows 204 to 208 and then tries 209 | Sixth one is rejected | "Cannot borrow: member 102 reached the limit of 5 items." Omar stayed at 5/5 |
| 7 | Sara returns Magazine 202 4 days late | EGP 1.00 | Fee was EGP 1.00 |
| 8 | Sara returns DVD 203 10 days late | EGP 10.00 | Fee was EGP 10.00 |
| 9 | Typed "abc" as a menu option, and "abc" as the member ID when returning | Message, program keeps running | "Invalid option, please choose from the menu." and "IDs and late days must be whole numbers." The menu came back both times |
| 10 | Registered a member with the already used ID 101, then added an 11th item after the catalogue was full | Not stored | "Cannot register member: a member with ID 101 already exists." and "Cannot add item: the catalogue is full." Nothing was stored |

Extra: returning with -3 late days printed "Cannot return: late days cannot be negative." and nothing changed.

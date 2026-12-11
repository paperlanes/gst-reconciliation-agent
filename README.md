# GST Invoice Reconciliation Agent

Reconciles a company's purchase register against GSTR-2B data to flag input tax credit (ITC) at risk —
replacing manual row-by-row matching in Excel.

**Tech:** Java 21 · Spring Boot · Spring Data JPA · H2 (PostgreSQL planned) · Lombok

## Problem
Businesses can claim ITC only for invoices their suppliers have reported in GSTR-1, which appear in GSTR-2B.
Mismatches between the company's books and GSTR-2B (missing filings, amount errors, invoice-number format
differences) mean lost credit or penalties.

## Planned match categories
| Status | Meaning |
|---|---|
| Matched | Same invoice in both (after normalization / ₹1 tolerance) |
| Mismatch | Found in both, but amount, date or GSTIN differs |
| Missing in 2B | In books only — ITC at risk |
| Missing in books | In GSTR-2B only |

## Sample data
`sample-data/` contains synthetic CSVs simulating a Tally purchase-register export and a GSTR-2B download
(simplified schema), with deliberately planted errors.

## Status
🚧 In progress — data model done; CSV ingestion and matching engine next.

## Roadmap
- [ ] CSV upload & parsing
- [ ] Rule-based matcher (invoice-number normalization, amount tolerance)
- [ ] Human review workflow (accept / override results)
- [ ] LLM explanations of mismatches + vendor follow-up email drafts (human-approved)
- [ ] Invoice image/PDF capture with LLM extraction
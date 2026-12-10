# gUFO-WAI-ARIA 1.2

A gUFO ontology of Accessible Rich Internet Applications (WAI-ARIA) 1.2, W3C Recommendation, 6 June 2023.

Namespace `https://hiltonroscoe.com/ns/gufo/aria#`. Turtle prefix `aria`.
The pinned edition is `references/REC-wai-aria-1.2-20230606.html`.
The ontology is licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). The pinned recommendation remains under the W3C document license.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import `https://hiltonroscoe.com/ns/gufo/coverage#`.

Definitions in the Turtle are original wording. `aria:specQuote` is declared and unused.

```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`.

Sibling checkouts, each at the default branch tip named in `ci/upstream.lock`:

- `../gufo-markup`
- `../gufo-selectors`
- `../gufo-citation`

`gufo-coverage` and `gufo-harness` are Maven dependencies. Callers of `gufo-ci` use `@main`.

## Modules

| File | Role |
|---|---|
| `ontology/foundational.ttl` | Spine. Imports gUFO and markup only. No domain class. Reference rows are in the comment. |
| `ontology/language.ttl` | The language, the recommendation, conformance, and violations. |
| `ontology/roles.ttl` | Role powertype and the role classes. |
| `ontology/attributes.ttl` | States, value properties, and identifier-reference relators. |
| `ontology/tree.ttl` | Accessible object, host element, focus, and the role attribute. |
| `ontology/host.ttl` | Imports Selectors Level 3 and does not declare a selector class. |
| `ontology/alignment.ttl` | `markup:alignsWith` only. Does not import DOM or HTML. |
| `ontology/examples.ttl` | Example individuals for the competency questions. |
| `ontology/references.ttl` | Citation records. Not loaded by the domain reasoner. |
| `ontology/clauses.ttl` | Leaf manifest. |
| `ontology/coverage.ttl` | One coverage entry per leaf. |
| `docs/clause-map.md` | Reference rows and the leaf table. |

An accessible object is a node of the accessibility tree. A host element is a different object. Some host elements are excluded from the tree. DOM, HTML, MathML, and SVG are citations of a different edition, not imports. Selectors Level 3 is the same edition as `gufo-selectors`, and section 8.7 uses `selectors:AttributeSelector`.

## Event-B

Read with `skills/eventb-spec-reading/SKILL.md` against the pinned recommendation. Camille text under `eventb/` is the source. The Rodin save is produced by the build and is not committed.

The closure document for clause 3.3 is `https://hiltonroscoe.com/ns/gufo/aria#language`. That document imports the spine, which imports gUFO and markup. It does not import the roles module, the attributes module, the tree module, Selectors, or CSS. `eventb/at-notification/` is the notification the user agent gives the application after a change in the accessibility API. The phase is machine state. The changed state is the occasion, not the after-state, and it is not a carrier.

The same clause asks authors to update the application and does not choose a value. That sentence is recorded. Focus movement, selector display, presentational exposure, host-language conflicts, the state-change channel, and author-error exposure are recorded in `eventb/behavior-coverage.ttl`. Each rationale names the clause and the closure. A class outside that closure is not given a machine, and this repository does not add an import to reach it.

Role classes, state and property classes, and the inclusion and exclusion rules for the accessibility tree are classifications. They are true of the individuals with no before and no after. Required owned elements and the superclass relation are shapes of individuals that are present together. Those sentences stay in the OWL modules. The registry does not import a reasoned module, and no reasoned module imports `https://hiltonroscoe.com/ns/gufo/eventb-coverage#`.

When the gate fails, use `skills/ontology-inconsistency-triage/`.

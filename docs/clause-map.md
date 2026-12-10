# Clause map for WAI-ARIA 1.2

Edition: Accessible Rich Internet Applications (WAI-ARIA) 1.2, W3C Recommendation, 6 June 2023.
Pinned copy: `references/REC-wai-aria-1.2-20230606.html`.
No corrigendum or erratum is in force for this edition.
Namespace: `https://hiltonroscoe.com/ns/gufo/aria#`.

The catalog crawl that lists 2026 drafts, and the 1999 namespaces edition, is not this bibliography.
WAI-ARIA 1.0 is a catalog member and is not in this recommendation's bibliography, so it is not a citation.

Reference rows, before any axiom. The same rows are in the spine comment.

| Construct | Relation | Decision |
|---|---|---|
| gUFO | Import | `http://purl.org/nemo/gufo#` |
| markup | Import | `https://hiltonroscoe.com/ns/gufo/markup#`. Publication, formal language, constraint, violation, and alignsWith stay there. |
| Selectors Level 3, 6 November 2018 | Import, T5 | Editions match. No owner axiom of `selectors:AttributeSelector` is false. `ontology/host.ttl` imports `https://hiltonroscoe.com/ns/gufo/selectors#language`. No new selector class. |
| DOM Standard, Living Standard | Citation, T2 | Modeled edition is DOM Standard Review Draft, 15 June 2020. Not an import and not a subclass. `aria:AccessibleObject` aligns with the DOM element in `ontology/alignment.ttl`. |
| HTML Standard, Living Standard | Citation, T2 | Modeled edition is HTML5, W3C Recommendation, 28 October 2014. Not an import and not a subclass. `aria:HostElement` aligns with the HTML element. |
| MathML 3.0 2nd Edition, 10 April 2014 | Citation, T2 | Modeled edition is MathML Core, Candidate Recommendation Snapshot, 24 June 2025, which has no domain class. No alignsWith. |
| SVG 2, Candidate Recommendation, 4 October 2018 | Citation, T2 | Modeled edition is SVG 2, Candidate Recommendation Snapshot, 6 October 2026, which has no domain class. No alignsWith. |
| Namespaces in XML 1.0 (Third Edition), 8 December 2009 | Citation, T4 | Editions match `gufo-xmlns`. This recommendation does not define an expanded name. Not an import. |
| AccName 1.2, Core-AAM 1.1, Core-AAM 1.2, RFC 2119, Role Attribute 1.0, UI Events key values, Web IDL, WAI-ARIA 1.1 | Citation, T4 | No ontology to import. Role Attribute 1.0 is not a separate repository; section 8.1 is `aria:RoleAttribute`. |

| Phase | Module | What it holds |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Spine. No domain class. |
| P2 | `ontology/language.ttl` | Language, recommendation, conformance, violations. |
| P3 | `ontology/roles.ttl` | Role powertype and role classes. |
| P4 | `ontology/attributes.ttl` | States, properties, tokens. |
| P5 | `ontology/tree.ttl`, `ontology/host.ttl`, `ontology/alignment.ttl` | Tree, host attribute, selector import, alignment. |

Citation records are `ontology/references.ttl`. That file is not loaded by the domain reasoner.
Leaves: 236. Encoded: 200. Recorded: 36.
A parent with a requirement keyword is its own leaf. Childless sections are leaves.

| Clause | Status | Term or rationale |
|---|---|---|
| `abstract` | recorded | no requirement keyword and no separate construct |
| `sotd` | recorded | no requirement keyword and no separate construct |
| `table-of-contents` | recorded | no requirement keyword and no separate construct |
| `dedication-0` | recorded | no requirement keyword and no separate construct |
| `x1-1-rich-internet-application-accessibility` | recorded | no requirement keyword and no separate construct |
| `x1-2-target-audience` | recorded | no requirement keyword and no separate construct |
| `x1-3-user-agent-support` | encoded | `UserAgent` |
| `x1-4-co-evolution-of-wai-aria-and-host-languages` | recorded | no requirement keyword and no separate construct |
| `x1-5-1-authoring-tools` | recorded | no requirement keyword and no separate construct |
| `x1-5-2-testing-practices-and-tools` | recorded | no requirement keyword and no separate construct |
| `x1-6-assistive-technologies` | recorded | This section describes assistive technologies as users of the accessibility tree |
| `x2-important-terms` | recorded | This glossary fixes meanings of terms used in the recommendation. Those meanings |
| `x3-conformance` | encoded | `Conformance` |
| `x3-1-non-interference-with-the-host-language` | encoded | `NonInterference` |
| `x3-2-all-wai-aria-in-dom` | encoded | `DomExposure` |
| `x3-3-assistive-technology-notifications-communicated-to-web-applications` | encoded | `AtNotification` |
| `x3-4-conformance-checkers` | encoded | `ConformanceChecker` |
| `x3-5-deprecated-requirements` | encoded | `DeprecatedRequirement` |
| `x4-1-wai-aria-roles` | encoded | `Role` |
| `x4-2-wai-aria-states-and-properties` | encoded | `State` |
| `x4-3-1-information-for-authors` | encoded | `Focus` |
| `x4-3-2-information-for-user-agents` | encoded | `FocusMove` |
| `x5-1-1-superclass-role` | encoded | `superclassRole` |
| `x5-1-2-subclass-roles` | encoded | `superclassRole` |
| `x5-1-3-related-concepts` | encoded | `relatedConcept` |
| `x5-1-4-base-concept` | encoded | `baseConcept` |
| `x5-2-1-abstract-roles` | encoded | `AbstractRole` |
| `x5-2-2-required-states-and-properties` | encoded | `requiresAttribute` |
| `x5-2-3-supported-states-and-properties` | encoded | `supportsAttribute` |
| `x5-2-4-inherited-states-and-properties` | encoded | `supportsAttribute` |
| `x5-2-5-prohibited-states-and-properties` | encoded | `prohibitsAttribute` |
| `x5-2-6-required-owned-elements` | encoded | `requiresOwnedRole` |
| `x5-2-7-required-context-role` | encoded | `requiresContextRole` |
| `x5-2-8-accessible-name-calculation` | recorded | Name and description computation is specified by Accessible Name and Description |
| `x5-2-8-1-name-computation` | recorded | Name computation is specified by Accessible Name and Description Computation 1.2 |
| `x5-2-8-2-description-computation` | recorded | Description computation is specified by Accessible Name and Description Computat |
| `x5-2-8-3-accessible-name-and-description-computation` | recorded | The combined name and description steps are specified by Accessible Name and Des |
| `x5-2-8-4-roles-supporting-name-from-author` | encoded | `nameFromAuthor` |
| `x5-2-8-5-roles-supporting-name-from-content` | encoded | `nameFromContent` |
| `x5-2-8-6-roles-which-cannot-be-named-name-prohibited` | encoded | `nameProhibited` |
| `x5-2-9-presentational-children` | encoded | `childrenPresentational` |
| `x5-2-10-implicit-value-for-role` | encoded | `implicitValue` |
| `x5-3-1-abstract-roles` | encoded | `AbstractRole` |
| `x5-3-2-widget-roles` | encoded | `widgetRoles` |
| `x5-3-3-document-structure-roles` | encoded | `documentStructureRoles` |
| `x5-3-4-landmark-roles` | encoded | `landmarkRoles` |
| `x5-3-5-live-region-roles` | encoded | `liveRegionRoles` |
| `x5-3-6-window-roles` | encoded | `windowRoles` |
| `x5-4-definition-of-roles` | encoded | `Role` |
| `alert` | encoded | `Alert` |
| `alertdialog` | encoded | `Alertdialog` |
| `application` | encoded | `Application` |
| `article` | encoded | `Article` |
| `banner` | encoded | `Banner` |
| `blockquote` | encoded | `Blockquote` |
| `button` | encoded | `Button` |
| `caption` | encoded | `Caption` |
| `cell` | encoded | `Cell` |
| `checkbox` | encoded | `Checkbox` |
| `code` | encoded | `Code` |
| `columnheader` | encoded | `Columnheader` |
| `combobox` | encoded | `Combobox` |
| `command` | encoded | `Command` |
| `complementary` | encoded | `Complementary` |
| `composite` | encoded | `Composite` |
| `contentinfo` | encoded | `Contentinfo` |
| `definition` | encoded | `Definition` |
| `deletion` | encoded | `Deletion` |
| `dialog` | encoded | `Dialog` |
| `directory` | encoded | `Directory` |
| `document` | encoded | `DocRole` |
| `emphasis` | encoded | `Emphasis` |
| `feed` | encoded | `Feed` |
| `figure` | encoded | `Figure` |
| `form` | encoded | `Form` |
| `generic` | encoded | `Generic` |
| `grid` | encoded | `Grid` |
| `gridcell` | encoded | `Gridcell` |
| `group` | encoded | `Group` |
| `heading` | encoded | `Heading` |
| `img` | encoded | `Img` |
| `input` | encoded | `Input` |
| `insertion` | encoded | `Insertion` |
| `landmark` | encoded | `Landmark` |
| `link` | encoded | `Link` |
| `list` | encoded | `List` |
| `listbox` | encoded | `Listbox` |
| `listitem` | encoded | `Listitem` |
| `log` | encoded | `Log` |
| `main` | encoded | `Main` |
| `marquee` | encoded | `Marquee` |
| `math` | encoded | `Math` |
| `mathml-example-with-embedded-tex-annotation` | recorded | no requirement keyword and no separate construct |
| `plain-html-or-polyfill-dom-result-of-the-mathml-quadratic-formula` | recorded | no requirement keyword and no separate construct |
| `meter` | encoded | `Meter` |
| `menu` | encoded | `Menu` |
| `menubar` | encoded | `Menubar` |
| `menuitem` | encoded | `Menuitem` |
| `menuitemcheckbox` | encoded | `Menuitemcheckbox` |
| `menuitemradio` | encoded | `Menuitemradio` |
| `navigation` | encoded | `Navigation` |
| `none` | encoded | `NoneRole` |
| `note` | encoded | `Note` |
| `option` | encoded | `Option` |
| `paragraph` | encoded | `Paragraph` |
| `presentation` | encoded | `Presentation` |
| `note-regarding-the-aria-1-1-none-role-0` | encoded | `PresentationalConflict` |
| `presentational-roles-conflict-resolution` | encoded | `PresentationalConflict` |
| `progressbar` | encoded | `Progressbar` |
| `radio` | encoded | `Radio` |
| `radiogroup` | encoded | `Radiogroup` |
| `range` | encoded | `Range` |
| `region` | encoded | `Region` |
| `roletype` | encoded | `Roletype` |
| `row` | encoded | `Row` |
| `rowgroup` | encoded | `Rowgroup` |
| `rowheader` | encoded | `Rowheader` |
| `scrollbar` | encoded | `Scrollbar` |
| `search` | encoded | `Search` |
| `searchbox` | encoded | `Searchbox` |
| `section` | encoded | `Section` |
| `sectionhead` | encoded | `Sectionhead` |
| `select` | encoded | `Select` |
| `separator` | encoded | `Separator` |
| `slider` | encoded | `Slider` |
| `spinbutton` | encoded | `Spinbutton` |
| `status` | encoded | `Status` |
| `strong` | encoded | `Strong` |
| `structure` | encoded | `Structure` |
| `subscript` | encoded | `Subscript` |
| `superscript` | encoded | `Superscript` |
| `switch` | encoded | `Switch` |
| `tab` | encoded | `Tab` |
| `table` | encoded | `Table` |
| `tablist` | encoded | `Tablist` |
| `tabpanel` | encoded | `Tabpanel` |
| `term` | encoded | `Term` |
| `textbox` | encoded | `Textbox` |
| `time` | encoded | `Time` |
| `timer` | encoded | `Timer` |
| `toolbar` | encoded | `Toolbar` |
| `tooltip` | encoded | `Tooltip` |
| `tree` | encoded | `Tree` |
| `treegrid` | encoded | `Treegrid` |
| `treeitem` | encoded | `Treeitem` |
| `widget` | encoded | `Widget` |
| `window` | encoded | `Window` |
| `x6-1-clarification-of-states-versus-properties` | encoded | `State` |
| `x6-2-1-related-concepts` | encoded | `relatedConcept` |
| `x6-2-2-used-in-roles` | encoded | `supportsAttribute` |
| `x6-2-3-inherits-into-roles` | encoded | `supportsAttribute` |
| `x6-2-4-value` | encoded | `valueOf` |
| `x6-3-1-multi-value-attribute-values` | encoded | `multiValue` |
| `x6-3-2-idl-reflection-of-aria-attributes` | recorded | The mixin and the getters are the Web IDL binding of the reflected states and pr |
| `x6-3-3-operating-system-accessibility-api-mapping-of-multi-value-aria-attributes` | recorded | Platform accessibility API mappings are specified by Core Accessibility API Mapp |
| `x6-3-4-1-example-attribute-usage` | recorded | This section is an example of attribute usage. The attributes it names are the q |
| `x6-4-translatable-states-and-properties` | encoded | `translatable` |
| `x6-5-global-states-and-properties` | encoded | `globalAttribute` |
| `x6-6-1-widget-attributes` | encoded | `WidgetAttribute` |
| `x6-6-2-live-region-attributes` | encoded | `LiveRegionAttribute` |
| `x6-6-3-drag-and-drop-attributes` | encoded | `DragDropAttribute` |
| `x6-6-4-relationship-attributes` | encoded | `RelationshipAttribute` |
| `aria-activedescendant` | encoded | `Activedescendant` |
| `aria-atomic` | encoded | `Atomic` |
| `aria-autocomplete` | encoded | `Autocomplete` |
| `aria-busy` | encoded | `Busy` |
| `aria-checked` | encoded | `Checked` |
| `aria-colcount` | encoded | `Colcount` |
| `aria-colindex` | encoded | `Colindex` |
| `aria-colspan` | encoded | `Colspan` |
| `aria-controls` | encoded | `Controls` |
| `aria-current` | encoded | `Current` |
| `aria-describedby` | encoded | `Describedby` |
| `aria-details` | encoded | `Details` |
| `aria-disabled` | encoded | `Disabled` |
| `aria-dropeffect` | encoded | `Dropeffect` |
| `aria-errormessage` | encoded | `Errormessage` |
| `aria-expanded` | encoded | `Expanded` |
| `aria-flowto` | encoded | `Flowto` |
| `aria-grabbed` | encoded | `Grabbed` |
| `aria-haspopup` | encoded | `Haspopup` |
| `aria-hidden` | encoded | `Hidden` |
| `aria-invalid` | encoded | `Invalid` |
| `aria-keyshortcuts` | encoded | `Keyshortcuts` |
| `aria-label` | encoded | `Label` |
| `aria-labelledby` | encoded | `Labelledby` |
| `aria-level` | encoded | `Level` |
| `aria-live` | encoded | `Live` |
| `aria-modal` | encoded | `Modal` |
| `aria-multiline` | encoded | `Multiline` |
| `aria-multiselectable` | encoded | `Multiselectable` |
| `aria-orientation` | encoded | `Orientation` |
| `aria-owns` | encoded | `Owns` |
| `aria-placeholder` | encoded | `Placeholder` |
| `aria-posinset` | encoded | `Posinset` |
| `aria-pressed` | encoded | `Pressed` |
| `aria-readonly` | encoded | `Readonly` |
| `aria-relevant` | encoded | `Relevant` |
| `aria-required` | encoded | `Required` |
| `aria-roledescription` | encoded | `Roledescription` |
| `aria-rowcount` | encoded | `Rowcount` |
| `aria-rowindex` | encoded | `Rowindex` |
| `aria-rowspan` | encoded | `Rowspan` |
| `aria-selected` | encoded | `Selected` |
| `aria-setsize` | encoded | `Setsize` |
| `aria-sort` | encoded | `Sort` |
| `aria-valuemax` | encoded | `Valuemax` |
| `aria-valuemin` | encoded | `Valuemin` |
| `aria-valuenow` | encoded | `Valuenow` |
| `aria-valuetext` | encoded | `Valuetext` |
| `x7-1-excluding-elements-from-the-accessibility-tree` | encoded | `TreeExclusion` |
| `x7-2-including-elements-in-the-accessibility-tree` | encoded | `AccessibleObject` |
| `x8-1-role-attribute` | encoded | `RoleAttribute` |
| `x8-2-state-and-property-attributes` | encoded | `StateAttribute` |
| `x8-3-focus-navigation` | encoded | `FocusMove` |
| `x8-4-implicit-wai-aria-semantics` | encoded | `ImplicitHostSemantics` |
| `x8-5-conflicts-with-host-language-semantics` | encoded | `HostSemanticConflict` |
| `x8-6-state-and-property-attribute-processing` | recorded | Ordered processing of state and property attributes is a procedure. OWL cannot s |
| `x8-6-1-id-reference-error-processing` | recorded | Identifier-reference repair is an ordered procedure. OWL cannot state that order |
| `x8-7-css-selectors` | encoded | `AttributeSelectorSupport` |
| `x9-1-roles` | encoded | `AuthorRoleError` |
| `x9-2-states-and-properties` | encoded | `AuthorStateError` |
| `x10-idl-interface` | recorded | The mixin and the getters are the Web IDL binding of the reflected states and pr |
| `x10-1-interface-mixin-ariamixin` | recorded | The interface mixin is the Web IDL binding. OWL cannot state a host-language int |
| `x10-2-1-disambiguation-pattern` | recorded | The disambiguation pattern is a Web IDL naming rule. OWL cannot state that namin |
| `x10-2-2-idl-attribute-name-notes-or-exceptions` | recorded | The notes are Web IDL naming exceptions. OWL cannot state those exceptions. The  |
| `x10-3-ariamixin-mixed-in-to-element` | recorded | Mixing the interface into the host element is the Web IDL binding. OWL cannot st |
| `x10-4-example-idl-attribute-usage` | recorded | This section is an example of IDL attribute usage. The attributes it names are t |
| `x11-privacy-and-security-considerations` | recorded | no requirement keyword and no separate construct |
| `a-mapping-wai-aria-value-types-to-languages` | recorded | This appendix maps value types onto host-language types. Token and the literal q |
| `b-substantive-changes-since-the-wai-aria-1-1-recommendation` | recorded | This appendix lists edits relative to the recommendation of 14 December 2017. Th |
| `c-1-participants-active-in-the-aria-wg-at-the-time-of-publication` | recorded | no requirement keyword and no separate construct |
| `c-2-other-aria-contributors-commenters-and-previously-active-participants` | recorded | no requirement keyword and no separate construct |
| `c-3-enabling-funders` | recorded | no requirement keyword and no separate construct |
| `d-1-normative-references` | recorded | This section is the normative bibliography. The citation records are the individ |
| `d-2-informative-references` | recorded | This section is the informative bibliography. The citation records are the indiv |

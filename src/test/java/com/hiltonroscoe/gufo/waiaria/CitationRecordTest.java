package com.hiltonroscoe.gufo.waiaria;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Citation records stay out of the domain reasoner.
 * A cited edition that is not the modeled edition is not an import.
 */
class CitationRecordTest {

    private static final String NS = FoundationalGateTest.NS;
    private static final String CITATION = "https://hiltonroscoe.com/ns/gufo/citation#";
    private static final List<String> NOT_IMPORTED = List.of(
            "https://hiltonroscoe.com/ns/gufo/dom#",
            "https://hiltonroscoe.com/ns/gufo/html#",
            "https://hiltonroscoe.com/ns/gufo/mathml#",
            "https://hiltonroscoe.com/ns/gufo/svg2#",
            "https://hiltonroscoe.com/ns/gufo/xmlns#",
            CITATION);

    @Test
    void domainModulesDoNotImportCitedOntologies() throws Exception {
        var imports = ModelFactory.createDefaultModel()
                .createProperty("http://www.w3.org/2002/07/owl#imports");
        var cited = ModelFactory.createDefaultModel().createProperty(CITATION + "citedEdition");
        for (String relative : FoundationalGateTest.DOMAIN_FILES) {
            Path file = FoundationalGateTest.ROOT.resolve(relative);
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            for (String iri : NOT_IMPORTED) {
                assertFalse(model.contains(null, imports, model.createResource(iri)), relative + " imports " + iri);
            }
            assertFalse(model.contains(null, cited, (org.apache.jena.rdf.model.RDFNode) null),
                    relative + " carries a citation record");
        }
    }

    @Test
    void citationModuleRecordsTheBibliography() throws Exception {
        Path references = FoundationalGateTest.ROOT.resolve("ontology/references.ttl");
        Model model = ModelFactory.createDefaultModel();
        model.read(references.toUri().toString(), "TTL");
        var imports = model.createProperty("http://www.w3.org/2002/07/owl#imports");
        for (String iri : List.of(
                "https://hiltonroscoe.com/ns/gufo/dom#",
                "https://hiltonroscoe.com/ns/gufo/html#",
                "https://hiltonroscoe.com/ns/gufo/mathml#",
                "https://hiltonroscoe.com/ns/gufo/svg2#",
                "https://hiltonroscoe.com/ns/gufo/xmlns#",
                "https://hiltonroscoe.com/ns/gufo/selectors#",
                "https://hiltonroscoe.com/ns/gufo/selectors#language")) {
            assertFalse(model.contains(null, imports, model.createResource(iri)), iri);
        }
        differing(model, "refDom",
                "DOM Standard, Living Standard",
                "https://hiltonroscoe.com/ns/gufo/dom#",
                "DOM Standard Review Draft, 15 June 2020");
        differing(model, "refHtml",
                "HTML Standard, Living Standard",
                "https://hiltonroscoe.com/ns/gufo/html#",
                "HTML5, W3C Recommendation, 28 October 2014");
        differing(model, "refMathml",
                "Mathematical Markup Language (MathML) Version 3.0 2nd Edition, 10 April 2014",
                "https://hiltonroscoe.com/ns/gufo/mathml#",
                "MathML Core, Candidate Recommendation Snapshot, 24 June 2025");
        differing(model, "refSvg",
                "Scalable Vector Graphics (SVG) 2, Candidate Recommendation, 4 October 2018",
                "https://hiltonroscoe.com/ns/gufo/svg2#",
                "SVG 2, Candidate Recommendation Snapshot, 6 October 2026");
        sameEdition(model, "refXmlns",
                "Namespaces in XML 1.0 (Third Edition), 8 December 2009",
                "https://hiltonroscoe.com/ns/gufo/xmlns#");

        Path markup = FoundationalGateTest.sibling("gufo-markup", "ontology", "foundational.ttl");
        Path citation = FoundationalGateTest.sibling("gufo-citation", "ontology", "gufo-citation.ttl");
        assertTrue(Files.isRegularFile(citation), "sibling ontology is required and was not found: " + citation);
        var gate = new Gate("https://hiltonroscoe.com/ns/gufo/aria/references#", List.of(references), List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(FoundationalGateTest.MARKUP, markup),
                new SupportOntology(CITATION, citation)),
                List.of(Bundled.gufoShapes()), List.of(), null);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static void differing(Model model, String local, String cited, String ontology, String modeled) {
        assertNotEquals(cited, modeled);
        assertEdition(model, local, cited, ontology, modeled);
    }

    private static void sameEdition(Model model, String local, String edition, String ontology) {
        assertEdition(model, local, edition, ontology, edition);
    }

    private static void assertEdition(Model model, String local, String cited, String ontology, String modeled) {
        Property citedProperty = model.createProperty(CITATION + "citedEdition");
        Property modeledBy = model.createProperty(CITATION + "modeledBy");
        Property modeledEdition = model.createProperty(CITATION + "modeledEdition");
        Resource publication = model.createResource(NS + local);
        Resource document = model.createResource(ontology);
        assertEquals(cited, publication.getProperty(citedProperty).getString(), local);
        assertEquals(document, publication.getProperty(modeledBy).getResource(), local);
        assertEquals(modeled, document.getProperty(modeledEdition).getString(), local);
    }
}

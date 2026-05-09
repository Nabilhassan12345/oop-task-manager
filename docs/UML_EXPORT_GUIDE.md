# UML Export Guide

This project includes an editable PlantUML file:

- `docs/UML_Class_Diagram.puml`

## Best Format Recommendation

- Use **PNG** for class discussions and quick preview.
- Optionally generate **PDF** too if your instructor asks for PDF explicitly.

## Export Option A (PlantUML Web Server)

1. Open [PlantUML Online Server](https://www.plantuml.com/plantuml/uml/).
2. Paste the content of `docs/UML_Class_Diagram.puml`.
3. Export as PNG.
4. Save as `UML_Class_Diagram.png`.

## Export Option B (Local PlantUML CLI)

If you have Java installed:

```bash
cd docs
java -jar plantuml.jar UML_Class_Diagram.puml
```

This generates `UML_Class_Diagram.png`.

## Final Submission Tip

Include both:

- `docs/UML_Class_Diagram.puml` (editable source)
- `UML_Class_Diagram.png` (final human-readable diagram)

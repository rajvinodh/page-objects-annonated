package pageobjects.processor;

import pageobjects.annotation.Component;
import pageobjects.annotation.Container;
import pageobjects.annotation.Item;
import pageobjects.annotation.Lazy;
import pageobjects.annotation.Screen;

import static pageobjects.processor.ProcessorConstants.*;

import javax.annotation.processing.*;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.*;
import javax.lang.model.type.DeclaredType;
import javax.tools.Diagnostic;
import javax.tools.JavaFileObject;
import java.io.IOException;
import java.io.Writer;
import java.util.*;

@SupportedAnnotationTypes({
        "pageobjects.annotation.Screen",
        "pageobjects.annotation.Component",
        "pageobjects.annotation.Item"
})
@SupportedOptions(OPTION_PLATFORM)
@SupportedSourceVersion(SourceVersion.RELEASE_17)
public class PageObjectProcessor extends AbstractProcessor {

    private String platform;

    @Override
    public synchronized void init(ProcessingEnvironment env) {
        super.init(env);
        platform = env.getOptions().getOrDefault(OPTION_PLATFORM, PLATFORM_ANDROID);
    }

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        if (roundEnv.processingOver()) return false;

        roundEnv.getElementsAnnotatedWith(Screen.class)
                .forEach(e -> generateScreen((TypeElement) e));
        roundEnv.getElementsAnnotatedWith(Component.class)
                .forEach(e -> generateComponent((TypeElement) e));
        roundEnv.getElementsAnnotatedWith(Item.class)
                .forEach(e -> generateItem((TypeElement) e));
        return true;
    }

    // -------------------------------------------------------------------------
    // Screen
    // -------------------------------------------------------------------------

    private void generateScreen(TypeElement schema) {
        String pkg       = getPackage(schema);
        String schemaFqn = pkg + "." + schema.getSimpleName();
        String name      = schema.getSimpleName() + "Screen";

        Set<String> imports = new TreeSet<>();
        StringBuilder body  = new StringBuilder();

        body.append(GEN_HEADER)
            .append(GEN_PUBLIC_CLASS).append(name).append(GEN_EXTENDS).append(schemaFqn).append(" {\n");
        appendNoArgConstructorWithAssignments(body, name, schema, imports);
        appendWaitForSync(body, schema, imports, name);
        body.append("}\n");

        writeFile(pkg + "." + name, buildFile(pkg, imports, body), schema);
    }

    // -------------------------------------------------------------------------
    // Component
    // -------------------------------------------------------------------------

    private void generateComponent(TypeElement schema) {
        String pkg       = getPackage(schema);
        String schemaFqn = pkg + "." + schema.getSimpleName();
        String name      = schema.getSimpleName() + "Component";

        Set<String> imports = new TreeSet<>();
        StringBuilder body  = new StringBuilder();

        body.append(GEN_HEADER)
            .append(GEN_PUBLIC_CLASS).append(name).append(GEN_EXTENDS).append(schemaFqn).append(" {\n");
        appendComponentConstructorWithAssignments(body, name, schema, imports);
        appendWaitForSync(body, schema, imports, name);
        body.append("}\n");

        writeFile(pkg + "." + name, buildFile(pkg, imports, body), schema);
    }

    // -------------------------------------------------------------------------
    // Item
    // -------------------------------------------------------------------------

    private void generateItem(TypeElement schema) {
        String pkg       = getPackage(schema);
        String schemaFqn = pkg + "." + schema.getSimpleName();
        String name      = schema.getSimpleName() + "Item";

        Set<String> imports = new TreeSet<>();
        StringBuilder body  = new StringBuilder();

        body.append(GEN_HEADER)
            .append(GEN_PUBLIC_CLASS).append(name).append(GEN_EXTENDS).append(schemaFqn).append(" {\n");
        appendNoArgConstructorWithAssignments(body, name, schema, imports);
        body.append("}\n");

        writeFile(pkg + "." + name, buildFile(pkg, imports, body), schema);
    }

    // -------------------------------------------------------------------------
    // Constructor generation
    // -------------------------------------------------------------------------

    private void appendNoArgConstructorWithAssignments(StringBuilder sb, String name,
                                                       TypeElement schema, Set<String> imports) {
        sb.append("\n    public ").append(name).append("() {\n");
        appendFieldAssignments(sb, schema, imports);
        sb.append("    }\n");
    }

    private void appendComponentConstructorWithAssignments(StringBuilder sb, String name,
                                                           TypeElement schema, Set<String> imports) {
        imports.add(IMPORT_SEARCH_CONTEXT);
        imports.add(IMPORT_BY);
        imports.add(IMPORT_SCROLL_DIRECTION);
        sb.append("\n")
          .append("    public ").append(name).append("(\n")
          .append("            SearchContext parent,\n")
          .append("            By locator,\n")
          .append("            ScrollDirection scrollDirection,\n")
          .append("            boolean waitSync,\n")
          .append("            boolean alwaysOnScreen) {\n")
          .append("        this.init(parent, locator, scrollDirection, waitSync, alwaysOnScreen);\n");
        appendFieldAssignments(sb, schema, imports);
        sb.append("    }\n");
    }

    // -------------------------------------------------------------------------
    // Field assignments
    // -------------------------------------------------------------------------

    private void appendFieldAssignments(StringBuilder sb, TypeElement schema, Set<String> imports) {
        for (VariableElement field : getFields(schema)) {
            AnnotationMirror element   = getAnnotationMirror(field, pageobjects.annotation.Element.class);
            AnnotationMirror container = getAnnotationMirror(field, Container.class);
            AnnotationMirror lazy      = getAnnotationMirror(field, Lazy.class);

            if (element != null)        appendElementAssignment(sb, field, element, imports);
            else if (container != null) appendContainerAssignment(sb, field, container, imports);
            else if (lazy != null)      appendLazyAssignment(sb, field, lazy, imports);
        }
    }

    private void appendElementAssignment(StringBuilder sb, VariableElement field,
                                         AnnotationMirror annotation, Set<String> imports) {
        imports.add(IMPORT_ELEMENT_PROXY);
        imports.add(IMPORT_SCROLL_DIRECTION);

        String name      = field.getSimpleName().toString();
        String by        = buildByExpression(getFindMirror(annotation), imports);
        String scroll    = getScrollDirection(annotation);
        boolean waitSync = getBooleanValue(annotation, ATTR_WAIT_SYNC);
        boolean alwaysOn = getBooleanValue(annotation, ATTR_ALWAYS_ON_SCREEN);

        sb.append(GEN_THIS).append(name)
          .append(" = new ElementProxy(\n")
          .append(GEN_PARAM_THIS).append(by).append(",\n")
          .append(GEN_SCROLL_DIR).append(scroll).append(", ")
          .append(waitSync).append(", ").append(alwaysOn).append(");\n");
    }

    private void appendContainerAssignment(StringBuilder sb, VariableElement field,
                                           AnnotationMirror annotation, Set<String> imports) {
        imports.add(IMPORT_SCROLL_DIRECTION);

        String name      = field.getSimpleName().toString();
        String by        = buildByExpression(getFindMirror(annotation), imports);
        String scroll    = getScrollDirection(annotation);
        boolean waitSync = getBooleanValue(annotation, ATTR_WAIT_SYNC);
        boolean alwaysOn = getBooleanValue(annotation, ATTR_ALWAYS_ON_SCREEN);

        TypeElement schemaType = (TypeElement) processingEnv.getTypeUtils().asElement(field.asType());
        String componentFqn    = getPackage(schemaType) + "." + schemaType.getSimpleName() + "Component";

        sb.append(GEN_THIS).append(name)
          .append(" = new ").append(componentFqn).append("(\n")
          .append(GEN_PARAM_THIS).append(by).append(",\n")
          .append(GEN_SCROLL_DIR).append(scroll).append(", ")
          .append(waitSync).append(", ").append(alwaysOn).append(");\n");
    }

    private void appendLazyAssignment(StringBuilder sb, VariableElement field,
                                      AnnotationMirror annotation, Set<String> imports) {
        imports.add(IMPORT_LAZY_PROXY);
        imports.add(IMPORT_SCROLL_DIRECTION);

        String name      = field.getSimpleName().toString();
        String by        = buildByExpression(getFindMirror(annotation), imports);
        String scroll    = getScrollDirection(annotation);
        boolean waitSync = getBooleanValue(annotation, ATTR_WAIT_SYNC);
        boolean alwaysOn = getBooleanValue(annotation, ATTR_ALWAYS_ON_SCREEN);

        DeclaredType fieldType = (DeclaredType) field.asType();
        TypeElement itemSchema = (TypeElement) processingEnv.getTypeUtils()
                .asElement(fieldType.getTypeArguments().get(0));
        String itemFqn         = getPackage(itemSchema) + "." + itemSchema.getSimpleName() + "Item";

        sb.append(GEN_THIS).append(name)
          .append(" = new LazyProxy<>(\n")
          .append(GEN_PARAM_THIS).append(by).append(",\n")
          .append("                ").append(itemFqn).append("::new,\n")
          .append(GEN_SCROLL_DIR).append(scroll).append(", ")
          .append(waitSync).append(", ").append(alwaysOn).append(");\n");
    }

    // -------------------------------------------------------------------------
    // waitForSync generation
    // -------------------------------------------------------------------------

    @SuppressWarnings({"java:S3776", "java:S135"})
    private void appendWaitForSync(StringBuilder sb, TypeElement schema, Set<String> imports,
                                    String generatedName) {
        List<String> alwaysOnConditions = new ArrayList<>();
        List<String> lazyConditions     = new ArrayList<>();
        List<String> optionalConditions = new ArrayList<>();

        List<VariableElement> fields = getFields(schema);
        Set<Integer> consumed = new HashSet<>();
        for (int i = 0; i < fields.size(); i++) {
            if (consumed.contains(i)) continue;
            VariableElement field = fields.get(i);
            AnnotationMirror element   = getAnnotationMirror(field, pageobjects.annotation.Element.class);
            AnnotationMirror container = getAnnotationMirror(field, Container.class);
            AnnotationMirror lazy      = getAnnotationMirror(field, Lazy.class);

            AnnotationMirror ann;
            if (element != null)        ann = element;
            else if (container != null) ann = container;
            else                        ann = lazy;
            if (ann == null) continue;
            if (!getBooleanValue(ann, ATTR_WAIT_SYNC)) continue;

            String fieldName = field.getSimpleName().toString();

            if (lazy != null) {
                lazyConditions.add("ExpectedConditions"
                        + ".numberOfElementsToBeMoreThan(" + fieldName + ".getLocator(), 0)");
                if (i + 1 < fields.size()) {
                    VariableElement next         = fields.get(i + 1);
                    AnnotationMirror nextElement = getAnnotationMirror(next, pageobjects.annotation.Element.class);
                    if (nextElement != null
                            && getBooleanValue(nextElement, ATTR_WAIT_SYNC)
                            && !getBooleanValue(nextElement, ATTR_ALWAYS_ON_SCREEN)) {
                        optionalConditions.add("ExpectedConditions"
                                + ".visibilityOfElementLocated("
                                + next.getSimpleName() + ".getLocator())");
                        consumed.add(i + 1);
                    }
                }
            } else {
                if (getBooleanValue(ann, ATTR_ALWAYS_ON_SCREEN)) {
                    alwaysOnConditions.add("ExpectedConditions"
                            + ".visibilityOfElementLocated(" + fieldName + ".getLocator())");
                }
            }
        }

        List<String> conditions = new ArrayList<>(alwaysOnConditions);
        conditions.addAll(lazyConditions);
        conditions.addAll(optionalConditions);

        sb.append("\n    @Override\n    public ").append(generatedName).append(" waitForSync() {\n");
        if (conditions.size() == 1) {
            imports.add(IMPORT_WAIT_FACTORY);
            imports.add(IMPORT_EXPECTED_CONDITIONS);
            sb.append("        WaitFactory.getInstance()\n")
              .append("                .until(").append(conditions.get(0)).append(");\n");
        } else if (conditions.size() > 1) {
            imports.add(IMPORT_WAIT_FACTORY);
            imports.add(IMPORT_EXPECTED_CONDITIONS);
            sb.append("        WaitFactory.getInstance()\n")
              .append("                .until(ExpectedConditions.or(\n");
            for (int i = 0; i < conditions.size(); i++) {
                sb.append("                        ").append(conditions.get(i));
                if (i < conditions.size() - 1) sb.append(",");
                sb.append("\n");
            }
            sb.append("                ));\n");
        }
        sb.append("        return this;\n    }\n");
    }

    // -------------------------------------------------------------------------
    // Locator building
    // -------------------------------------------------------------------------

    private AnnotationMirror getFindMirror(AnnotationMirror annotation) {
        AnnotationValue findValue = getAnnotationValue(annotation, platform);
        if (findValue == null) return null;
        return (AnnotationMirror) findValue.getValue();
    }

    private String buildByExpression(AnnotationMirror find, Set<String> imports) {
        if (find == null) {
            error("Missing @Find for platform '" + platform + "'");
            return "null";
        }

        String accessibilityId = getStringValue(find, "accessibilityId");
        String resourceId      = getStringValue(find, "resourceId");
        String uiAutomator     = getStringValue(find, "uiAutomator");
        String xpath           = getStringValue(find, "xpath");
        String predicate       = getStringValue(find, "predicate");
        String classChain      = getStringValue(find, "classChain");
        String className       = getStringValue(find, "className");

        if (!accessibilityId.isEmpty()) {
            imports.add(IMPORT_APPIUM_BY);
            return "AppiumBy.accessibilityId(\"" + escape(accessibilityId) + "\")";
        }
        if (!resourceId.isEmpty()) {
            imports.add(IMPORT_APPIUM_BY);
            return "AppiumBy.id(\"" + escape(resourceId) + "\")";
        }
        if (!uiAutomator.isEmpty()) {
            imports.add(IMPORT_APPIUM_BY);
            return "AppiumBy.androidUIAutomator(\"" + escape(uiAutomator) + "\")";
        }
        if (!predicate.isEmpty()) {
            imports.add(IMPORT_APPIUM_BY);
            return "AppiumBy.iOSNsPredicateString(\"" + escape(predicate) + "\")";
        }
        if (!classChain.isEmpty()) {
            imports.add(IMPORT_APPIUM_BY);
            return "AppiumBy.iOSClassChain(\"" + escape(classChain) + "\")";
        }
        if (!className.isEmpty()) {
            imports.add(IMPORT_BY);
            return "By.className(\"" + escape(className) + "\")";
        }
        if (!xpath.isEmpty()) {
            imports.add(IMPORT_BY);
            return "By.xpath(\"" + escape(xpath) + "\")";
        }

        error("@Find has no locator set for platform '" + platform + "'");
        return "null";
    }

    // -------------------------------------------------------------------------
    // Annotation mirror helpers
    // -------------------------------------------------------------------------

    private AnnotationMirror getAnnotationMirror(Element element, Class<?> annotationClass) {
        String target = annotationClass.getCanonicalName();
        return element.getAnnotationMirrors().stream()
                .filter(m -> m.getAnnotationType().toString().equals(target))
                .findFirst()
                .orElse(null);
    }

    private AnnotationValue getAnnotationValue(AnnotationMirror mirror, String key) {
        if (mirror == null) return null;
        for (Map.Entry<? extends ExecutableElement, ? extends AnnotationValue> entry
                : processingEnv.getElementUtils().getElementValuesWithDefaults(mirror).entrySet()) {
            if (entry.getKey().getSimpleName().toString().equals(key))
                return entry.getValue();
        }
        return null;
    }

    private String getStringValue(AnnotationMirror mirror, String key) {
        AnnotationValue v = getAnnotationValue(mirror, key);
        return v == null ? "" : (String) v.getValue();
    }

    private boolean getBooleanValue(AnnotationMirror mirror, String key) {
        AnnotationValue v = getAnnotationValue(mirror, key);
        return v != null && (Boolean) v.getValue();
    }

    private String getScrollDirection(AnnotationMirror mirror) {
        AnnotationValue v = getAnnotationValue(mirror, ATTR_SCROLL_DIRECTION);
        if (v == null) return "NONE";
        return ((VariableElement) v.getValue()).getSimpleName().toString();
    }

    // -------------------------------------------------------------------------
    // File assembly helpers
    // -------------------------------------------------------------------------

    private List<VariableElement> getFields(TypeElement type) {
        return type.getEnclosedElements().stream()
                .filter(e -> e.getKind() == ElementKind.FIELD)
                .map(e -> (VariableElement) e)
                .toList();
    }

    private String getPackage(TypeElement type) {
        return processingEnv.getElementUtils()
                .getPackageOf(type)
                .getQualifiedName()
                .toString();
    }

    private void writeFile(String qualifiedName, StringBuilder content, Element origin) {
        try {
            JavaFileObject file = processingEnv.getFiler().createSourceFile(qualifiedName, origin);
            try (Writer w = file.openWriter()) {
                w.write(content.toString());
            }
        } catch (IOException e) {
            error("Failed to write " + qualifiedName + ": " + e.getMessage());
        }
    }

    private StringBuilder buildFile(String pkg, Set<String> imports, StringBuilder body) {
        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(pkg).append(";\n");
        if (!imports.isEmpty()) {
            sb.append("\n");
            for (String imp : imports) {
                sb.append("import ").append(imp).append(";\n");
            }
        }
        sb.append("\n").append(body);
        return sb;
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private void error(String message) {
        processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, "[PageObjectProcessor] " + message);
    }
}

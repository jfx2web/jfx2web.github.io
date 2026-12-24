package jfx2web.mixed;

import static luvml.A.*;
import static luvml.E.*;

import javafx.beans.property.SimpleIntegerProperty;
import jfx2web.*;
import luvtea.App;
import org.teavm.jso.dom.html.HTMLDocument;

/** Runs in the browser: jfx2web controls in one element of the page, a luvtea view in another. Both follow one JavaFX property. */
public final class Mixed {
    static final SimpleIntegerProperty cups = new SimpleIntegerProperty(3);

    public static void main(String[] args) {
        Theme.modena();
        var slider = new Slider(0, 10, cups.get());
        slider.valueProperty().addListener((o, was, now) -> cups.set((int) Math.round(now.doubleValue())));
        cups.addListener((o, was, now) -> { if (Math.round(slider.getValue()) != now.intValue()) slider.setValue(now.intValue()); });
        var label = new Label();
        label.textProperty().bind(cups.asString().concat(" cups"));
        Live.mount("fx", new HBox(12, slider, label));

        var tea = App.mount(HTMLDocument.current().getElementById("tea"), () -> div(
            button(id("less"), onclick(() -> cups.set(Math.max(0, cups.get() - 1))), "Drink one"),
            span(id("cups"), " " + "☕".repeat(cups.get()))));
        cups.addListener((o, was, now) -> tea.update(() -> { }));
    }
}

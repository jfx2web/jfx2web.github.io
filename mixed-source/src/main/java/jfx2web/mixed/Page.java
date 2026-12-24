package jfx2web.mixed;

import static luvml.A.*;
import static luvml.E.*;
import static luvue.VA.*;

import java.nio.file.*;
import luvml.o.HtmlRenderer;

/** Runs on the server, or here once at build time: luvml writes the whole page, luvue the part that Vue runs. */
public final class Page {
    static final String VUE = "Vue.createApp({ data: () => ({ guests: ['Ada', 'Grace'], name: '' }), methods: { add() { if (this.name) this.guests.push(this.name); this.name = ''; } } }).mount('#vue');";
    static final String CSS = "body { font: 15px system-ui, sans-serif; max-width: 640px; margin: 32px auto; padding: 0 16px } section { border: 1px solid #ccc; border-radius: 8px; padding: 4px 16px 16px; margin: 16px 0 } h2 { font-size: 16px }";

    public static void main(String[] args) throws Exception {
        var page = html(lang("en"),
            head(meta(charset("utf-8")), meta(name("viewport"), content("width=device-width, initial-scale=1")), title("Four ways to write one page: jfx2web"), style(CSS)),
            body(
                h1("One HTML page, four ways to write it, all from Java"),
                section(h2("1. luvml: plain HTML, written on the server"),
                    p(id("ssr"), "This text and the whole page around it are HTML that Java wrote before the page was opened.")),
                section(h2("2. jfx2web: JavaFX controls"), div(id("fx"))),
                section(h2("3. luvtea: a view in Java, in the browser"), div(id("tea")),
                    p("It follows the same JavaFX property as the slider above. Move the slider, or drink a cup.")),
                section(h2("4. luvue: a Vue template, written in Java"),
                    div(id("vue"),
                        ul(li(vFor("guest in guests"), "{{ guest }}")),
                        input(vModel("name"), vOn("keyup.enter", "add"), placeholder("Guest")),
                        button(vClick("add"), "Add"))),
                p("The ", a(href("https://github.com/jfx2web/jfx2web.github.io/tree/main/mixed-source"), "source of this page"), " is two Java classes. ", a(href("../"), "More demos")),
                script(src("vue.global.prod.js")), script(VUE),
                script(src("mixed.js")), script("mixed([]);")));
        Files.writeString(Path.of(args[0]), "<!DOCTYPE html>\n" + HtmlRenderer.asString(page));
    }
}

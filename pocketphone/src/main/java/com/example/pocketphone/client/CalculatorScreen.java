package com.example.pocketphone.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class CalculatorScreen extends PhoneScreen {
    private String display = "0";
    private double acc = 0;
    private char op = 0;
    private boolean fresh = true;

    public CalculatorScreen() {
        super(Component.literal("Calc"));
    }

    private void key(int col, int row, String label, Runnable r) {
        int bw = 30, bh = 20;
        addRenderableWidget(Button.builder(Component.literal(label), b -> r.run())
                .bounds(sx + 3 + col * (bw + 2), sy + 28 + row * (bh + 2), bw, bh).build());
    }

    @Override
    protected void buildApp() {
        String[][] rows = {{"7", "8", "9", "/"}, {"4", "5", "6", "*"}, {"1", "2", "3", "-"}, {"C", "0", "=", "+"}};
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                String k = rows[r][c];
                key(c, r, k, () -> press(k.charAt(0)));
            }
        }
    }

    private void press(char c) {
        if (Character.isDigit(c)) {
            if (fresh || display.equals("0")) display = String.valueOf(c); else if (display.length() < 12) display += c;
            fresh = false;
        } else if (c == 'C') {
            display = "0"; acc = 0; op = 0; fresh = true;
        } else {
            double cur = Double.parseDouble(display);
            if (op != 0 && !fresh) acc = apply(acc, cur, op); else acc = cur;
            display = fmt(acc);
            op = c == '=' ? 0 : c;
            fresh = true;
        }
    }

    private static double apply(double a, double b, char op) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> b == 0 ? 0 : a / b;
            default -> b;
        };
    }

    private static String fmt(double v) {
        String s = (v == Math.rint(v) && Math.abs(v) < 1e11) ? String.valueOf((long) v) : String.format("%.6f", v).replaceAll("0+$", "").replaceAll("\\.$", "");
        return s.length() > 12 ? s.substring(0, 12) : s;
    }

    @Override
    protected void renderApp(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(sx + 3, sy + 6, sx + sw - 3, sy + 24, 0xFF000000);
        g.drawString(this.font, Component.literal(display), sx + sw - 6 - this.font.width(display), sy + 11, 0xFFFFFFFF, false);
    }
}

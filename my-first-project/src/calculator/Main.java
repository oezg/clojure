package calculator;

import clojure.java.api.Clojure;

public class Main {
    public static void main(String[] args) {
        Clojure.var("clojure.core", "require").invoke(Clojure.read("shop.core"));
        Clojure.var("shop.core", "print-net-income").invoke();
    }
}
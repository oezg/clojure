(ns shop.core)

(def earned-amounts
  {"Bubblegum" 202,
  "Toffee" 118,
  "Pancake" 80,
  "Ice cream" 2250,
  "Doughnut" 1075,
  "Milk chocolate" 1680})

(defn print-amounts []
  (println "Earned amount:")
  (doseq [[item amount] earned-amounts]
    (println (str item ": $" amount))))

(defn print-income []
  (let [income (reduce + (vals earned-amounts))]
    (println (str "\nIncome: $" income))
    income))

(defn subtract-expense [prompt income]
  (println prompt "expenses:")
  (let [expense (Integer/parseInt (read-line))]
    (- income expense)))

(defn print-net-income []
  (print-amounts)
  (->> (print-income)
      (subtract-expense "Staff")
      (subtract-expense "Other")
      (str "Net income: $")
      println))
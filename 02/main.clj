(ns problem02)

(def max-n 4000000)
(defn fibonacci
  ([] (fibonacci 1 1))
  ([a b] (lazy-seq (cons a (fibonacci b (+ a b)))))
)
(def even-fibonacci (filter even? (fibonacci)))
(def solution (reduce (fn [sum x] (if (>= x max-n) (reduced sum) (+ sum x))) even-fibonacci))
(println solution)

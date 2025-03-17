(ns clojuremain.core-test
  (:require [clojure.test :refer :all]
            [clojuremain.core :refer :all]))

(deftest fwd-infer-test
  (testing fwd-infer
    (is (= (fwd-infer '(if a b) '#{(not b)}) '#{(if a b) (not a) (not b)} 
           )
        )
     (is (= (fwd-infer 'a '#{(if a b) (if b c)}) '#{(if a b) a c (if b c) b}
           )
        )
     (is (= (fwd-infer '(and (not (not (if a b))) a) '#{}) '#{(if a b) (not (not (if a b))) a (and (not (not (if a b))) a) b}
           )
        )
    )
)
(deftest not-elimination-test
  (testing not-elimination
    (is (= (not-elimination '(not x)) '#{}
            )
           )
    (is (= (not-elimination '(not (not a))) '#{a}
           )
        )
    (is (= (not-elimination '(not (not (and a b)))) '#{(and a b)}
                 )
              )
    (is (= (not-elimination '(not (not (not (not c))))) '#{(not(not c))}
                       )
                    )
        )
    )

(deftest and-elimination-test
  (testing and-elimination
    (is (= (and-elimination '(and x y)) '#{x y}
           )
        )
    (is (= (and-elimination '(and (not x) (not y))) '#{(not x) (not y)}
           )
        )
    (is (= (and-elimination '(and x (not y))) '#{x (not y)}
           )
        )
    )
  )
(deftest modus-ponens-test
  (testing modus-ponens
    (is (= (modus-ponens '(if x y) '#{x}) '#{y}
           )
        )
    (is (= (modus-ponens '(if (not x) y) '#{(not x)}) '#{y}
           )
        )
    )
  )
(deftest modus-tollens-test
  (testing modus-tollens
    (is (= (modus-tollens '(if x y) '#{(not y)}) '#{(not x)}
           )
        )
    (is (= (modus-tollens '(if (not x) y) '#{(not y)}) '#{(not(not x))}
           )
        )
    )
  )

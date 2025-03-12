(ns clojuremain.core-test
  (:require [clojure.test :refer :all]
            [clojuremain.core :refer :all]))

(deftest evalexp-testp1
  (testing evalexp
    (is (= (fwd-infer '(if a b) '#{(not b)}) '#{(if a b) (not a) (not b)} 
           )
        )
     (is (= (fwd-infer 'a '#{(if a b) (if b c)}) '#{(if a b) a c (if b c) b}
           )
        )
     (is (= (fwd-infer '(and (not (not (if a b))) a) '#{}) '#{(if a b) (not a) (not b)} 
           )
        )
    )
)


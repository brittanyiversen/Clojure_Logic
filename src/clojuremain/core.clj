(ns clojuremain.core)

(defn not-elimination [not-prop]
  (if (and (list? not-prop)
           (= 'not (first not-prop))
           (list? (second not-prop))
           (= 'not (first (second not-prop))))
    #{(second (second not-prop))}
    #{}))

(defn and-elimination [and-prop]
  (if (and (list? and-prop)
           (= 'and (first and-prop)))
    (set (rest and-prop))
    #{}))

(defn modus-ponens [if-prop kb]
  (if (and (list? if-prop)
           (= 'if (first if-prop)))
    (let [x (second if-prop)
          y (nth if-prop 2)]
      (if (contains? kb x)
        #{y}
        #{}))
    #{}))

(defn modus-tollens [if-prop kb]
  (if (and (list? if-prop)
           (= 'if (first if-prop)))
    (let [x (second if-prop)
          y (nth if-prop 2)
          not-y (list 'not y)]
      (if (contains? kb not-y)
        #{(list 'not x)}
        #{}))
    #{}))

(defn elim-step
  "One step of the elimination inference procedure."
  [prop kb]
  (let [facts (concat (not-elimination prop)
                      (and-elimination prop)
                      (modus-ponens prop kb)
                      (modus-tollens prop kb))]
    (reduce (fn [acc fact] (conj acc fact)) #{} facts)))

(defn fwd-infer [prop kb]
  (let [kb (conj kb prop)
        new-facts (reduce (fn [acc fact]
                            (reduce conj acc (elim-step fact kb)))
                          #{} kb)]
    (if (every? kb new-facts)
      kb
      (fwd-infer prop (reduce conj kb new-facts))))
  )

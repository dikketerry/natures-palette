(ns natures-palette.colors
  (:require [quil.core :as q]))

(def colors
  ;; reviewed
  {
   :whites
   [{:name "Snow White"
     :hsb [0.0 0.0 100.0]} ; pure white

    {:name "Reddish White"
     :hsb [4.0 3.0 96.5]} ; subtle warm pink tone

    {:name "Purplish White"
     :hsb [282.0 4.5 95.2]} ; light violet tinge

    {:name "Yellowish White"
     :hsb [52.0 7.0 96.7]} ; soft ivory

    {:name "Orange-coloured White"
     :hsb [32.0 7.8 96.4]} ; very faint peachy hue

    {:name "Greenish White"
     :hsb [96.0 5.2 96.8]} ; subtle mint undertone

    {:name "Skimmed-Milk White"
     :hsb [210.0 2.0 97.5]} ; faint bluish-grey, soft and milky

    {:name "Greyish White"
     :hsb [220.0 2.5 94.2]} ; cool pale grey-white
    ]

  ;; not reviewed
  :greys
   [{:name "Ash Grey"
     :hsb [40.0 7.0 66.0]} ; warm, soft earthy grey

    {:name "Smoke Grey"
     :hsb [210.0 4.0 70.0]} ; neutral, mid-light smoke grey

    {:name "French Grey"
     :hsb [210.0 5.0 78.0]} ; elegant, soft bluish-grey

    {:name "Pearl Grey"
     :hsb [220.0 3.0 85.0]} ; pale, cool grey

    {:name "Yellowish Grey"
     :hsb [50.0 8.0 72.0]} ; warm, yellow-toned grey

    {:name "Bluish Grey"
     :hsb [200.0 10.0 75.0]} ; muted blue-grey

    {:name "Greenish Grey"
     :hsb [100.0 8.0 70.0]} ; subtle sage-grey

    {:name "Blackish Grey"
     :hsb [0.0 0.0 25.0]} ; deep charcoal
    ]

  ;; not reviewed
  :blacks
   [{:name "Greyish Black"
     :hsb [220.0 4.0 10.0]} ; cool, neutral, dusty black

    {:name "Bluish Black"
     :hsb [210.0 8.0 9.0]} ; cool black with a faint navy undertone

    {:name "Greenish Black"
     :hsb [100.0 7.0 9.0]} ; deep black with a subtle olive tint

    {:name "Pitch (Brownish Black)"
     :hsb [25.0 12.0 8.0]} ; warm, slightly brownish black

    {:name "Reddish Black"
     :hsb [350.0 10.0 9.0]} ; very dark maroon undertone

    {:name "Ink Black"
     :hsb [220.0 5.0 7.0]} ; deep cool black, hint of blue-grey

    {:name "Velvet Black"
     :hsb [0.0 3.0 8.0]} ; soft, rich black, very subtle warmth
    ]
   }
  )

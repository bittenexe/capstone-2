package com.pluralsight;

public enum Shell {
    CORN("Corn"),
     FLOUR("Flour"),
     HARD("Hard"),
      BOWL("Bowl");


      private final String name;

     Shell(String name) {
         this.name = name;
      }

      public String getName() {
          return this.name;
      }
 }



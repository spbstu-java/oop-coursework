#!/bin/sh
set -eu
cd "$(dirname "$0")"
mkdir -p .build
javac --release 17 -encoding UTF-8 -d .build \
  CourseworkApp.java \
  oop-lab-01/src/CarStrategy.java oop-lab-01/src/Hero.java oop-lab-01/src/MoveStrategy.java \
  oop-lab-01/src/PlaneStrategy.java oop-lab-01/src/Point.java oop-lab-01/src/WalkStrategy.java \
  oop-lab-02/src/AnnotationMethodInvoker.java oop-lab-02/src/Food.java \
  oop-lab-02/src/Repeat.java oop-lab-02/src/Zebra.java \
  oop-lab-03/Dictionary.java oop-lab-03/FileReadException.java oop-lab-03/InvalidFileFormatException.java \
  oop-lab-04/src/StreamTasks.java
java -cp .build CourseworkApp

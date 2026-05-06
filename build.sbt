// ============================================================
// build.sbt — Configuration principale du projet SBT
// Projet : Plateforme de gestion universitaire AcademiaOS
// ============================================================

ThisBuild / scalaVersion := "2.13.12"
ThisBuild / version      := "1.0.0"
ThisBuild / organization := "universite"

// Nom du projet racine
lazy val root = (project in file("."))
  .settings(
    name := "gestion-universitaire-scala",

    // --------------------------------------------------------
    // Dépendances du projet
    // --------------------------------------------------------
    libraryDependencies ++= Seq(

      // Apache Spark — moteur Big Data
      "org.apache.spark" %% "spark-core" % "3.5.0",
      "org.apache.spark" %% "spark-sql"  % "3.5.0",

      // PostgreSQL — base de données relationnelle
      "org.postgresql" % "postgresql" % "42.7.1",

      // Lecture/écriture CSV (alternative légère à Spark pour petits fichiers)
      "com.github.tototoshi" %% "scala-csv" % "1.3.10",

      // Logging professionnel
      "ch.qos.logback"             % "logback-classic" % "1.4.14",
      "com.typesafe.scala-logging" %% "scala-logging"  % "3.9.5",

      // Configuration (lecture de fichiers .conf)
      "com.typesafe" % "config" % "1.4.3",

      // Tests unitaires
      "org.scalatest" %% "scalatest" % "3.2.17" % Test
    ),

    // --------------------------------------------------------
    // Options du compilateur Scala
    // --------------------------------------------------------
    scalacOptions ++= Seq(
      "-deprecation",       // avertit pour les APIs dépréciées
      "-feature",           // avertit pour les fonctionnalités avancées
      "-unchecked",         // vérifications supplémentaires à la compilation
      "-Xlint"              // activations des linting warnings
    ),

    // --------------------------------------------------------
    // Configuration de l'exécution (évite les conflits Spark)
    // --------------------------------------------------------
    run / fork := true,
    javaOptions ++= Seq(
      "--add-opens=java.base/sun.nio.ch=ALL-UNNAMED",
      "--add-opens=java.base/java.nio=ALL-UNNAMED"
    )
  )
// .g8フォルダにあるテンプレートを使用し、コードを自動生成
// 詳細は以下を参照
// http://www.foundweekends.org/giter8/scaffolding.html

// Eclipse連携プラグイン
addSbtPlugin("com.github.sbt" % "sbt-eclipse" % "6.2.0")

// テンプレ自動生成（form等）
addSbtPlugin("org.foundweekends.giter8" % "sbt-giter8-scaffold" % "0.18.0")

// Play FrameworkをSBTで使えるようにするプラグイン（ターミナルでサーバー起動させるため）
addSbtPlugin("org.playframework" % "sbt-plugin" % "3.0.10")


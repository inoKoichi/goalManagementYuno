// Play Frameworkと標準機能の読込
import play.sbt.PlayJava
import play.sbt.PlayImport._

// プロジェクト名
name := "development"

// アプリケーションバージョン
version := "1.0"

// プロジェクト定義
// Java版のPlayとして動作 enablePlugins(PlayJava)
lazy val root = (project in file(".")).enablePlugins(PlayJava)

scalaVersion := "2.13.18"

// 依存ライブラリ
// guice 依存性注入（DI）
// jdbc  DB接続
// MySQLドライバ
libraryDependencies ++= Seq(
  guice,
  jdbc,
  "com.mysql" % "mysql-connector-j" % "8.0.33"
)
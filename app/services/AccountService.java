package services;

import play.db.DBApi;
import play.db.Database;
import javax.inject.Inject;
import java.sql.*;
import java.util.*;
import models.Account;

public class AccountService {

	private final Database db;

	// 依存性注入（DI）
	// DB接続情報をPlayから受け取り、defaultデータベースに接続する
	@Inject
	public AccountService(Database db) {
		this.db = db;
	}

	// 一覧取得（accountテーブル全データ）
	public List<Account> findAll() {
		List<Account> list = new ArrayList<>();

		// DB接続取得
		try (Connection conn = db.getConnection()) {
			// accountテーブルの全件取得SQLを準備
			PreparedStatement ps = conn.prepareStatement("SELECT * FROM account");
			// SQLを実行して結果を受取
			ResultSet rs = ps.executeQuery();

			// 1行ずつデータを取出、オブジェクトに追加
			while (rs.next()) {
				Account a = new Account();
				a.accountId = rs.getInt("account_id");
				a.userId = rs.getInt("user_id");
				a.userName = rs.getString("user_name");
				a.mailAddress = rs.getString("mail_address");
				a.createDatetime = rs.getTimestamp("create_datetime");
				a.updateDatetime = rs.getTimestamp("update_datetime");
				a.deleteDatetime = rs.getTimestamp("delete_datetime");
				list.add(a);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}

	// 1件取得
	public Account findById(Integer id) {
		Account a = new Account();

		// DB接続取得
		try (Connection conn = db.getConnection()) {
			// IDを条件に1件だけ取得するSQLを準備
			PreparedStatement ps = conn.prepareStatement(
					"SELECT * FROM account WHERE account_id = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();

			// 該当データが存在する場合のみ処理実行
			if (rs.next()) {
				a.accountId = rs.getInt("account_id");
				a.userId = rs.getInt("user_id");
				a.userName = rs.getString("user_name");
				a.mailAddress = rs.getString("mail_address");
				a.createDatetime = rs.getTimestamp("create_datetime");
				a.updateDatetime = rs.getTimestamp("update_datetime");
				a.deleteDatetime = rs.getTimestamp("delete_datetime");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return a;
	}

	// 新規登録
	public void insert(Account a) {
		// DB接続取得
		try (Connection conn = db.getConnection()) {
			// accountテーブルに新規データを追加するSQLを準備
			PreparedStatement ps = conn.prepareStatement(
					"INSERT INTO account(user_id, user_name, mail_address) VALUES(?, ?, ?)");
			ps.setInt(1, a.userId);
			ps.setString(2, a.userName);
			ps.setString(3, a.mailAddress);
			// INSERT実行
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// 更新
	public void update(Account a) {
		// DB接続取得
		try (Connection conn = db.getConnection()) {
			// IDを条件に名前・メールアドレスを更新するSQLを準備
			PreparedStatement ps = conn.prepareStatement(
					"UPDATE account SET user_name=?, mail_address=? WHERE account_id=?");
			ps.setString(1, a.userName);
			ps.setString(2, a.mailAddress);
			ps.setInt(3, a.accountId);
			// UPDATE実行
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// 削除
	public void delete(Integer id) {
		// DB接続取得
		try (Connection conn = db.getConnection()) {
			// 指定されたIDを条件に削除するSQLを準備
			PreparedStatement ps = conn.prepareStatement(
					"DELETE FROM account WHERE account_id=?");
			ps.setInt(1, id);
			// DELETE実行
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}

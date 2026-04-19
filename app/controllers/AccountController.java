package controllers;

import play.mvc.*;
import play.mvc.Http;
import services.AccountService;
import models.Account;

import javax.inject.Inject;
import java.util.List;
import play.data.FormFactory;

public class AccountController extends Controller {

    private final AccountService service;
    private final FormFactory formFactory;

    @Inject
    public AccountController(AccountService service, FormFactory formFactory) {
        this.service = service;
        this.formFactory = formFactory;
    }

    // 一覧
    public Result list() {
        List<Account> accounts = service.findAll();
        return ok(views.html.account.list.render(accounts));
    }

    // 登録画面
    public Result createForm() {
        return ok(views.html.account.create.render());
    }

    // 登録処理
    public Result create(Http.Request request) {
        Account account = formFactory.form(Account.class).bindFromRequest(request).get();
        service.insert(account);
        return redirect("/accounts");
    }

    // 編集画面
    public Result editForm(Integer id) {
        Account account = service.findById(id);
        return ok(views.html.account.edit.render(account));
    }

    // 更新処理
    public Result update(Http.Request request, Integer id) {
        Account account = formFactory.form(Account.class).bindFromRequest(request).get();
        account.accountId = id;
        service.update(account);
        return redirect("/accounts");
    }

    // 削除確認画面
    public Result deleteForm(Integer id) {
        Account account = service.findById(id);
        return ok(views.html.account.delete.render(account));
    }

    // 削除処理
    public Result delete(Integer id) {
        service.delete(id);
        return redirect("/accounts");
    }
}

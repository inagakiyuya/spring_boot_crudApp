package com.example.crudapp.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.crudapp.domain.user.model.MUser;
import com.example.crudapp.domain.user.service.UserService;
import com.example.crudapp.form.UserDetailForm;

import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping("/user")
@Slf4j
public class UserDetailController {

    private final UserService userService;
    private final ModelMapper modelMapper;

    public UserDetailController(UserService userService, ModelMapper modelMapper) {
        this.userService = userService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/detail/{userId:.+}")
    public String getUser(UserDetailForm form, Model model, @PathVariable("userId") String userId) {

        // ユーザーを1件取得
        MUser user = userService.selectUser(userId);
        user.setPassword(null);

        // MUserをformに変換
        form = modelMapper.map(user, UserDetailForm.class);
        form.setSalaryList(user.getSalaryList());

        // Modelに登録
        model.addAttribute("userDetailForm", form);

        // ユーザー詳細画面を表示
        return "user/detail";
    }

    @PostMapping(value = "/detail/{userId:.+}", params = "update")
    public String executeUpdateUser(UserDetailForm form, Model model, @PathVariable("userId") String userId) {

        try {
            // ユーザーを1件取得
            MUser user = userService.selectUser(userId);

            // 画面で入力された値を既存ユーザーへ反映する
            modelMapper.map(form, user);

            // Form の hidden userIdはdevToolで編集可能
            // Form の hidden userId で上書きされないように引数から取得したuserIdを再度設定しなおす
            user.setUserId(userId);

            // ユーザー情報を更新
            userService.updateUserInfo(user);
        } catch (Exception e) {
            log.error("ユーザー更新でエラー", e);
        }

        // ユーザー一覧画面にリダイレクト
        return "redirect:/user/list";
    }

    @PostMapping(value = "/detail/{userId:.+}", params = "delete")
    public String executeDeleteUser(UserDetailForm form, Model model, @PathVariable("userId") String userId) {

        // ユーザーを1件取得
        MUser user = userService.selectUser(userId);

        // ユーザー情報を削除
        userService.deleteUserInfo(user);

        // ユーザー一覧画面にリダイレクト
        return "redirect:/user/list";
    }
}

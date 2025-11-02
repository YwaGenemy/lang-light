package com.ywa.demos.langlight;

import com.intellij.openapi.actionSystem.AnAction;

import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.editor.colors.EditorColors;
import com.intellij.openapi.editor.colors.EditorColorsManager;
import com.intellij.openapi.editor.colors.EditorColorsScheme;
import com.intellij.openapi.ui.Messages;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.awt.im.InputContext;
import java.util.Timer;
import java.util.TimerTask;

public class LangLightAction extends AnAction {

    private final Timer timer = new Timer(true); // true = фоновой поток

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Messages.showMessageDialog("LangLight Runned"," :З",Messages.getInformationIcon());

        Editor editor = e.getData(com.intellij.openapi.actionSystem.CommonDataKeys.EDITOR);
        if (editor == null) {
            Messages.showMessageDialog("No active editor found", "LangLight", Messages.getInformationIcon());
            return;
        }


        //  таймер, по интервалам запускается снова
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                // обновление каретки
                updateCaretColor();
            }
        }, 0, 200);
    }

    private void updateCaretColor() {
        String lang = InputContext.getInstance().getLocale().getLanguage();
        EditorColorsScheme scheme = EditorColorsManager.getInstance().getGlobalScheme();

        if ("en".equals(lang)) {
            scheme.setColor(EditorColors.CARET_COLOR, new Color(188, 126, 224)); // EN
        } else if ("ru".equals(lang)) {
            scheme.setColor(EditorColors.CARET_COLOR, new Color(140, 255, 153)); // RU
        }

        EditorColorsManager.getInstance().setGlobalScheme(scheme);
    }

    @Override
    public boolean isDumbAware() {
        return true;
    }

}

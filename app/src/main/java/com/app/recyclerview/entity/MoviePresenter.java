package com.app.recyclerview.entity;

import android.view.View;

import com.app.recyclerview.utils.Tips;

/**
 * Created by luoxiongwen on 16/10/24.
 */

public class MoviePresenter {
    public void buyTicket(View view, Movie movie) {
        Tips.show("buy ticket: " + movie.name);
    }
}

/*
 * SPDX-FileCopyrightText: Cosmic-OS
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.permissioncontroller.theme;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import app.cosmic.core.Globe;
import app.cosmic.pages.CosmicPages;
import app.cosmic.pages.Dresser;
import app.cosmic.pages.Page;
import app.cosmic.pages.PageBook;
import app.cosmic.pages.PageHero;

import java.util.HashMap;
import java.util.Map;

/**
 * Puts the pages about permissions, default apps and special access under the sky of the theme,
 * like Settings, which they are opened from.
 */
@RequiresApi(Build.VERSION_CODES.BAKLAVA)
public final class ThemedPages implements PageBook {
    /** The colours that Settings has for what these pages are about. */
    private static final int PRIVACY = 0xFF6FD3E8;
    private static final int APPS = 0xFF8FB4FF;
    private static final int USAGE = 0xFFB9A4FF;
    private static final int UNUSED = 0xFFFFD266;

    private final Map<String, Globe> mPlanets = new HashMap<>();

    private ThemedPages() {}

    /** Lets every page of {@code app} wear the theme and follow it. */
    public static void install(@NonNull Application app) {
        CosmicPages.install(app, new ThemedPages());
    }

    @Override
    @Nullable
    public Page pageOf(@NonNull Activity activity, @NonNull Fragment fragment) {
        return null;
    }

    @Override
    @NonNull
    public Globe planetOf(@NonNull Activity activity, @Nullable Fragment fragment) {
        final Object page = fragment != null ? fragment : activity;
        return mPlanets.computeIfAbsent(page.getClass().getName(),
                name -> PageHero.Companion.planet(colourOf(name), name.hashCode() & 0xFFFF));
    }

    @Override
    public boolean isPlain(@NonNull Activity activity) {
        return false;
    }

    @Override
    public boolean dress(@NonNull Activity activity, @Nullable Fragment fragment,
            @NonNull View view, @NonNull Dresser dresser) {
        return false;
    }

    private static int colourOf(String page) {
        if (page.contains("UnusedApps")) {
            return UNUSED;
        }
        if (page.contains("Usage") || page.contains("PermissionDetails")
                || page.contains("DataSharing")) {
            return USAGE;
        }
        if (page.contains(".role.") || page.contains(".appinteraction.")) {
            return APPS;
        }
        return PRIVACY;
    }
}

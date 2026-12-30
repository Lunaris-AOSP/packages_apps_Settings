package com.android.settings.custom.utils

import android.content.Context
import android.content.pm.PackageInfo
import android.os.UserHandle

class AppUtils {
    public fun getCloneableAppList(context: Context): List<PackageInfo> {
        val packageList: List<PackageInfo> =
            context.getPackageManager().getInstalledPackagesAsUser(/* flags*/ 0, UserHandle.myUserId())
        val cloneableApps = context.resources
            .getStringArray(com.android.internal.R.array.cloneable_apps)
            .toHashSet()

        return packageList.filter {
            val appInfo = it.applicationInfo
            val packageName = appInfo?.packageName
            val isSystemApp = appInfo?.isSystemApp()
            val isResourceOverlay = appInfo?.isResourceOverlay()

            (packageName != null && cloneableApps.contains(packageName))
                || (isSystemApp == false && isResourceOverlay == false)
        }
    }

    public fun getCloneableAppListStr(context: Context): List<String> {
        return getCloneableAppList(context).map {
                x -> x.packageName
            }.toList()
    }
}

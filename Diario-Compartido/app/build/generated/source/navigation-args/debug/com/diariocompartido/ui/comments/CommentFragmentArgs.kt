package com.diariocompartido.ui.comments

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class CommentFragmentArgs(
  public val entryId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("entryId", this.entryId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("entryId", this.entryId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): CommentFragmentArgs {
      bundle.setClassLoader(CommentFragmentArgs::class.java.classLoader)
      val __entryId : String?
      if (bundle.containsKey("entryId")) {
        __entryId = bundle.getString("entryId")
        if (__entryId == null) {
          throw IllegalArgumentException("Argument \"entryId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"entryId\" is missing and does not have an android:defaultValue")
      }
      return CommentFragmentArgs(__entryId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): CommentFragmentArgs {
      val __entryId : String?
      if (savedStateHandle.contains("entryId")) {
        __entryId = savedStateHandle["entryId"]
        if (__entryId == null) {
          throw IllegalArgumentException("Argument \"entryId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"entryId\" is missing and does not have an android:defaultValue")
      }
      return CommentFragmentArgs(__entryId)
    }
  }
}

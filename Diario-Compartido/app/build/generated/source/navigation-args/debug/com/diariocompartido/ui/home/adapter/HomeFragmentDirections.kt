package com.diariocompartido.ui.home.adapter

import android.os.Bundle
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.diariocompartido.R
import kotlin.Int
import kotlin.String

public class HomeFragmentDirections private constructor() {
  private data class ActionHomeFragmentToCommentFragment(
    public val entryId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_HomeFragment_to_CommentFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("entryId", this.entryId)
        return result
      }
  }

  public companion object {
    public fun actionHomeFragmentToCommentFragment(entryId: String): NavDirections =
        ActionHomeFragmentToCommentFragment(entryId)

    public fun actionHomeFragmentToAddEntryFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_HomeFragment_to_AddEntryFragment)
  }
}

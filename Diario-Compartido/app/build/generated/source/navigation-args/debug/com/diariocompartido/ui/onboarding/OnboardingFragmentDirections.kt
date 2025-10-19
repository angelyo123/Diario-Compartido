package com.diariocompartido.ui.onboarding

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.diariocompartido.R

public class OnboardingFragmentDirections private constructor() {
  public companion object {
    public fun actionOnboardingFragmentToHomeFragment(): NavDirections =
        ActionOnlyNavDirections(R.id.action_OnboardingFragment_to_HomeFragment)
  }
}

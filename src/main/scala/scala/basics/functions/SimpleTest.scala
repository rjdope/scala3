package scala.basics.functions

object SimpleTest extends App {
  def isAccountAllowed(isLoggedIn: Boolean, isBlocked: Boolean): Boolean =
    isLoggedIn && !isBlocked
  def hasContentAccess(isFreeContent: Boolean, hasSubscription: Boolean): Boolean =
    isFreeContent || hasSubscription
  def authorizePlayback(isLoggedIn: Boolean, isBlocked: Boolean, isContentAvailable: Boolean, isFreeContent: Boolean, hasSubcription: Boolean): String =
    if !isLoggedIn then "Please Login"
    else if !isAccountAllowed(isLoggedIn, isBlocked) then "Account Blocked"
    else if !hasContentAccess(isFreeContent, hasSubcription) then "Subscription required"
    else "Access granted"

  val result = authorizePlayback(true, false, true, false, true)
  println(s"OTT: $result")


}

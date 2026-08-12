/*
WriteTag
tag = @since
tagFormat = (default)null
tokens = METHOD_DEF
violateExecutionOnNonTightHtml = (default)false


*/

package com.puppycrawl.tools.checkstyle.checks.javadoc.writetag;

class InputWriteTagMethodModifierBeforeAnnotation {
    // violation 4 lines below 'Javadoc comment is missing @since tag.'
    /**
     * some doc
     */
    public @Deprecated void modifierBeforeAnnotation() {
    }
}

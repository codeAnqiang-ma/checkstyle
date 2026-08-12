/*
WriteTag
tag = @since
tagFormat = (default)null
tokens = ENUM_CONSTANT_DEF
violateExecutionOnNonTightHtml = (default)false


*/

package com.puppycrawl.tools.checkstyle.checks.javadoc.writetag;

public enum InputWriteTagEnumConstantWithoutJavadoc {

    // violation 4 lines below 'Javadoc comment is missing @since tag.'
    /**
     * doc for FIRST
     */
    FIRST,

    SECOND,

    // violation 4 lines below 'Javadoc comment is missing @since tag.'
    /**
     * doc for THIRD
     */
    @Deprecated
    THIRD
}

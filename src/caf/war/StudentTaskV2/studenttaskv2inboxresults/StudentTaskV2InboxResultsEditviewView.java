/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2inboxresults;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU-User
 *
 */
@ManagedBean(name = "StudentTaskV2InboxResultsEditviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentTaskV2InboxResults/edit", beanType = BeanType.PAGE)
public class StudentTaskV2InboxResultsEditviewView extends com.webmethods.caf.faces.bean.search.BaseSearchResultOptionsPageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private transient caf.war.StudentTaskV2.studenttaskv2inboxresults.StudentTaskV2InboxResults studentTaskV2InboxResults = null;
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{CreateErrorTag.authCredentials.authenticationMethod}", "1"},
		{"#{CreateErrorTag.authCredentials.requiresAuth}", "true"},
	};
	/**
	 * @return
	 */
	protected String getSearchResultControlId() {
		return "searchResultsTableControl";
	}

	public caf.war.StudentTaskV2.studenttaskv2inboxresults.StudentTaskV2InboxResults getStudentTaskV2InboxResults()  {
		if (studentTaskV2InboxResults == null) {
		    studentTaskV2InboxResults = (caf.war.StudentTaskV2.studenttaskv2inboxresults.StudentTaskV2InboxResults)resolveExpression("#{StudentTaskV2InboxResults}");
		}
		return studentTaskV2InboxResults;
	}

	public caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

}
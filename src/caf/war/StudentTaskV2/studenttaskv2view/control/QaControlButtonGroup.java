package caf.war.StudentTaskV2.studenttaskv2view.control;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.webmethods.caf.faces.annotations.BeanType;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;

/**
 * This bean holds the information for the QA Control buttons
 * @author Paddy
 *
 */

@ManagedBean(name = "QaControlButtonGroup")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class QaControlButtonGroup extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private ButtonVisualProperties pass = null;
	private static final String[][] PASS_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties fail_ReturnToUser = null;
	private static final String[][] FAIL_RETURNTOUSER_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties fail_Progress = null;
	private static final String[][] FAIL_PROGRESS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String buttonGroupColour = "background-color: #AA93A2";

	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.getFail_Progress().release();
    	this.getFail_ReturnToUser().release();
    	this.getPass().release();
    }

	public ButtonVisualProperties getPass()  {
		if (pass == null) {
			pass = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(PASS_PROPERTY_BINDINGS, pass, "pass", false, false);
		return pass;
	}

	public void setPass(ButtonVisualProperties pass)  {
		this.pass = pass;
	}

	public ButtonVisualProperties getFail_ReturnToUser()  {
		if (fail_ReturnToUser == null) {
			fail_ReturnToUser = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(FAIL_RETURNTOUSER_PROPERTY_BINDINGS, fail_ReturnToUser, "fail_ReturnToUser", false, false);
		return fail_ReturnToUser;
	}

	public void setFail_ReturnToUser(ButtonVisualProperties fail_ReturnToUser)  {
		this.fail_ReturnToUser = fail_ReturnToUser;
	}

	public ButtonVisualProperties getFail_Progress()  {
		if (fail_Progress == null) {
			fail_Progress = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(FAIL_PROGRESS_PROPERTY_BINDINGS, fail_Progress, "fail_Progress", false, false);
		return fail_Progress;
	}

	public void setFail_Progress(ButtonVisualProperties fail_Progress)  {
		this.fail_Progress = fail_Progress;
	}

	public java.lang.String getButtonGroupColour()  {
		
		return buttonGroupColour;
	}

	public void setButtonGroupColour(java.lang.String buttonGroupColour)  {
		this.buttonGroupColour = buttonGroupColour;
	};
}
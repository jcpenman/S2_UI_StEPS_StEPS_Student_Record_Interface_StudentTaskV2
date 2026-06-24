package caf.war.StudentTaskV2.studenttaskv2view.control;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.webmethods.caf.faces.annotations.BeanType;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;

/**
 * This bean holds the information for the Info buttons
 * @author Paddy
 *
 */
@ManagedBean(name = "InfoButtonGroup")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class InfoButtonGroup extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private ButtonVisualProperties displayMessages = null;
	private static final String[][] DISPLAYMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties workflowHistory = null;
	private static final String[][] WORKFLOWHISTORY_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String buttonGroupColour = "background-color: #A2BAA0";

	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans 
     */
    protected void release() {
    	this.getDisplayMessages().release();
    	this.getWorkflowHistory().release();
    }

	public ButtonVisualProperties getDisplayMessages()  {
		if (displayMessages == null) {
			displayMessages = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(DISPLAYMESSAGES_PROPERTY_BINDINGS, displayMessages, "displayMessages", false, false);
		return displayMessages;
	}

	public void setDisplayMessages(ButtonVisualProperties displayMessages)  {
		this.displayMessages = displayMessages;
	}

	public ButtonVisualProperties getWorkflowHistory()  {
		if (workflowHistory == null) {
			workflowHistory = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(WORKFLOWHISTORY_PROPERTY_BINDINGS, workflowHistory, "workflowHistory", false, false);
		return workflowHistory;
	}

	public void setWorkflowHistory(ButtonVisualProperties workflowHistory)  {
		this.workflowHistory = workflowHistory;
	}

	public java.lang.String getButtonGroupColour()  {
		
		return buttonGroupColour;
	}

	public void setButtonGroupColour(java.lang.String buttonGroupColour)  {
		this.buttonGroupColour = buttonGroupColour;
	};
}
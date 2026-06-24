package caf.war.StudentTaskV2.studenttaskv2view.control;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.webmethods.caf.faces.annotations.BeanType;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;

/**
 * This bean holds the information for the Reassignment buttons
 * @author Paddy
 *
 */
@ManagedBean(name = "ReassignButtonGroup")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ReassignButtonGroup extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private ButtonVisualProperties reassignToWorkQueue = null;
	private static final String[][] REASSIGNTOWORKQUEUE_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties reassignToUser = null;
	private static final String[][] REASSIGNTOUSER_PROPERTY_BINDINGS = new String[][] {
	};
	private ButtonVisualProperties reassignToTeamLeader = null;
	private static final String[][] REASSIGNTOTEAMLEADER_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String buttonGroupColour = "background-color: #8F9DAD";
	
	/**
     * This method reverts the values of the bean back to default values and propagates the action
     * to any child beans 
     */
    protected void release() {
    	this.getReassignToTeamLeader().release();
    	this.getReassignToUser().release();
    	this.getReassignToWorkQueue().release();
    }

	public ButtonVisualProperties getReassignToWorkQueue()  {
		if (reassignToWorkQueue == null) {
			reassignToWorkQueue = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(REASSIGNTOWORKQUEUE_PROPERTY_BINDINGS, reassignToWorkQueue, "reassignToWorkQueue", false, false);
		return reassignToWorkQueue;
	}

	public void setReassignToWorkQueue(ButtonVisualProperties reassignToWorkQueue)  {
		this.reassignToWorkQueue = reassignToWorkQueue;
	}

	public ButtonVisualProperties getReassignToUser()  {
		if (reassignToUser == null) {
			reassignToUser = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(REASSIGNTOUSER_PROPERTY_BINDINGS, reassignToUser, "reassignToUser", false, false);
		return reassignToUser;
	}

	public void setReassignToUser(ButtonVisualProperties reassignToUser)  {
		this.reassignToUser = reassignToUser;
	}

	public ButtonVisualProperties getReassignToTeamLeader()  {
		if (reassignToTeamLeader == null) {
			reassignToTeamLeader = new ButtonVisualProperties();
		}
	
	    resolveDataBinding(REASSIGNTOTEAMLEADER_PROPERTY_BINDINGS, reassignToTeamLeader, "reassignToTeamLeader", false, false);
		return reassignToTeamLeader;
	}

	public void setReassignToTeamLeader(ButtonVisualProperties reassignToTeamLeader)  {
		this.reassignToTeamLeader = reassignToTeamLeader;
	}

	public java.lang.String getButtonGroupColour()  {
		
		return buttonGroupColour;
	}

	public void setButtonGroupColour(java.lang.String buttonGroupColour)  {
		this.buttonGroupColour = buttonGroupColour;
	}

}
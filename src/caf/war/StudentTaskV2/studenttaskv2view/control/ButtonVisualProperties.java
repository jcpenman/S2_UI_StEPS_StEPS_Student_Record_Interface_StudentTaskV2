package caf.war.StudentTaskV2.studenttaskv2view.control;

/**
 * This class should be inherited from to control the disabling and rendering of buttons on the task view
 * @author Paddy
 *
 */
public class ButtonVisualProperties {

	private boolean isDisabled;
	private boolean isRendered=true;
	
	/**
     * This method reverts the values of the bean back to default values and propagates the action
     * to any child beans 
     */
	protected void release() {
		this.setDisabled(false);
		this.setRendered(false);
	}
	
	public boolean isDisabled() {
		return isDisabled;
	}
	public void setDisabled(boolean isDisabled) {
		this.isDisabled = isDisabled;
	}
	public boolean isRendered() {
		return isRendered;
	}
	public void setRendered(boolean isRendered) {
		this.isRendered = isRendered;
	}
}

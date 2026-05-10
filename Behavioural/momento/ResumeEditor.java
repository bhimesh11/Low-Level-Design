package com.pm.DesignPattrens.Behavioural.momento;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

//orginator
class ResumeEditor {

	private String name;
	private String education;
	private String experience;
	private List<String> skills;

	public void setName(String name) {
		this.name = name;
	}

	public void setEducation(String education) {
		this.education = education;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

	public void printResume() {
		System.out.println("x:----- Resume -----");
		System.out.println("Name: " + name);
		System.out.println("Education: " + education);
		System.out.println("Experience: " + experience);
		System.out.println("Skills: " + skills);
		System.out.println("x:------------------");
	}

	public Memonto Save() {
		return new Memonto(name, education, experience, List.copyOf(skills));
	}

	public void restore(Memonto memento) {
		this.name = memento.getName();
		this.education = memento.getEducation();
		this.experience = memento.getExperience();
		this.skills = memento.getSkills();
	}

	public static class Memonto {

		private final String name;
		private final String education;
		private final String experience;
		private final List<String> skills;

		public Memonto(String name, String education, String experience, List<String> skills) {
			this.name = name;
			this.education = education;
			this.experience = experience;
			this.skills = skills;
		}

		private String getName() {
			return name;
		}

		private String getEducation() {
			return education;
		}

		private String getExperience() {
			return experience;
		}

		private List<String> getSkills() {
			return skills;
		}
	}
}

class ResumeHistory {
	private Stack<ResumeEditor.Memonto> history = new Stack<>();

	public void save(ResumeEditor res) {
		history.push(res.Save());
	}

	public void undo(ResumeEditor res) {
		if (!history.isEmpty()) {
			res.restore(history.pop());
		}
	}
}

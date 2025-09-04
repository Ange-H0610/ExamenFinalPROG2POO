class GradeCalculator {
    public static double getExamGrade(Exam exam, Student student, Instant t, List<Note> notes) {
        for (Note n : notes) {
            if (n.getEtudiant().getId() == student.getId() &&
                n.getExam().getId() == exam.getId()) {
                return n.getValeurAInstant(t);
            }
        }
        return -1;
    }

}
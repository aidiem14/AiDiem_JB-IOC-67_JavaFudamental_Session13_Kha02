package Kha02;

import java.util.ArrayList;
import java.util.List;

class AttendanceManager implements Manage<Student> {
    private List<Student> list = new ArrayList<>();

    @Override
    public void add(Student item) {
        list.add(item);
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < list.size()) {
            list.set(index, item);
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < list.size()) {
            list.remove(index);
        }
    }

    @Override
    public void display() {
        if (list.isEmpty()) {
            System.out.println("Danh sách sinh viên trống!");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
    }

    // Hàm hỗ trợ tìm index theo ID sinh viên
    public int findIndexById(String id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) return i;
        }
        return -1;
    }
}

package com.exercise.services;

import java.util.List;
import java.util.Optional;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import com.exercise.entities.User;
import com.exercise.repositories.UserRepository;
import com.exercise.services.exceptions.DatabaseException;
import com.exercise.services.exceptions.ResourceNotFoundExceptions;

@Service
public class UserService {

	@Autowired
	private UserRepository repository;

	public User insert(User user) {
		return repository.save(user);
	}

	public List<User> findAll() {
		return repository.findAll();
	}

	public User findById(Long id) {
		Optional<User> obj = repository.findById(id);
		return obj.orElseThrow(()->new ResourceNotFoundExceptions(id));
	}

	public void delete(Long id) {
		try {
			repository.deleteById(id);
		}catch(EmptyResultDataAccessException e) {
			throw new ResourceNotFoundExceptions(id);
		}catch(DataIntegrityViolationException e) {
			throw new DatabaseException(e.getMessage());
		}
	}

	public User update(Long id, User userPost) {
		try {
			User userDoBanco = repository.getReferenceById(id);
			updateData(userDoBanco, userPost);
		return repository.save(userDoBanco);
		}catch(EntityNotFoundException e) {
			throw new ResourceNotFoundExceptions(id);
		}
	}

	private void updateData(User userDoBanco, User userPos) {
		userDoBanco.setName(userPos.getName());
		userDoBanco.setEmail(userPos.getEmail());
		userDoBanco.setPhone(userPos.getPhone());

	}

}

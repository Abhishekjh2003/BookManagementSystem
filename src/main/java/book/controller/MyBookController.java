package book.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import book.dao.BookDAO;
import book.dto.Book;

@Controller
public class MyBookController {
	
	BookDAO bookDAO=new BookDAO();

	@RequestMapping("/add")
	@ResponseBody
	public String addBook( @ModelAttribute Book book) {
//		System.out.println(book);
		bookDAO.add(book);
		return "book added";
	}

	@RequestMapping("/fid")
//	@ResponseBody
//	public ModelAndView fetchBookById(@RequestParam("id") int id) 
	public ModelAndView fetchBookById(@ModelAttribute Book bk) {
		Book book= bookDAO.fetchById(bk.getId());
		
		ModelAndView modelAndView=new ModelAndView("ViewById.jsp"); 
		modelAndView.addObject("data",book);
		return modelAndView;
	}

//	@RequestMapping("/did/{id}")
	@RequestMapping("/did")
//	@ResponseBody
//	public String deletedBookById(@PathVariable("id") int id) 
	public ModelAndView deletedBookById(@ModelAttribute Book book){
		 bookDAO.deleteById(book.getId());
		List<Book> list=bookDAO.fetchAll();
		ModelAndView modelAndView=new ModelAndView("ViewAll.jsp");
		modelAndView.addObject("allbook",list);
		return modelAndView;
	}

	@RequestMapping("/fall")
	@ResponseBody
	public ModelAndView fetchAllBooks() {
		List<Book> list=bookDAO.fetchAll();
		ModelAndView modelAndView=new ModelAndView("ViewAll.jsp");
		modelAndView.addObject("allbook",list);
		return modelAndView;
	}

	@RequestMapping("/dall")
	@ResponseBody
	public String deleteAllBooks() {
		return bookDAO.deleteAll();
		
	}

	@RequestMapping("/edit")
	@ResponseBody
	public ModelAndView updateBookById(@ModelAttribute Book book) {
		bookDAO.updateById(book);
		List<Book> list=bookDAO.fetchAll();
		ModelAndView modelAndView=new ModelAndView("ViewAll.jsp");
		modelAndView.addObject("allbook",list);
		return modelAndView;
	}
	
	
}
